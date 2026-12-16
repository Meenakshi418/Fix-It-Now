
package com.example.spring_learning.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;

import com.example.spring_learning.dto.ServiceRequestDTO;
import com.example.spring_learning.dto.ServiceRequestResponseDTO;
import com.example.spring_learning.entity.Business;
import com.example.spring_learning.entity.Customer;
import com.example.spring_learning.entity.ServiceRequest;
import com.example.spring_learning.entity.Technician;

import com.example.spring_learning.repository.BusinessRepository;
import com.example.spring_learning.repository.CustomerRepository;
import com.example.spring_learning.repository.ServiceRequestRepository;
import com.example.spring_learning.repository.TechnicianRepository;


@ExtendWith(MockitoExtension.class)
class ServiceRequestServiceTest {

    @Mock
    private ServiceRequestRepository requestRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private BusinessRepository businessRepository;

    @Mock
    private TechnicianRepository technicianRepository;

    @InjectMocks
    private ServiceRequestService requestService;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "customer@example.com", null)
        );
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    // Helper to create a customer
    private Customer createCustomer() {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setEmail("customer@example.com");
        customer.setName("Test Customer");
        return customer;
    }

    // Helper to create a business
    private Business createBusiness() {
        Business business = new Business();
        business.setId(2L);
        business.setEmail("business@example.com");
        business.setName("QuickFix");
        return business;
    }

    // Helper to create a technician
    private Technician createTechnician(Business business) {
        Technician technician = new Technician();
        technician.setId(4L);
        technician.setEmail("technician@example.com");
        technician.setName("Rohan");
        technician.setBusiness(business);
        return technician;
    }

    // Helper to create a service request
    private ServiceRequest createRequest(
            Customer customer, Business business,
            Technician technician, String status) {

        ServiceRequest request = new ServiceRequest();
        request.setId(3L);
        request.setDescription("AC is not cooling");
        request.setCategory("AC Repair");
        request.setStatus(status);
        request.setCustomer(customer);
        request.setBusiness(business);
        request.setTechnician(technician);

        return request;
    }

    @Test
    void createRequestSuccessfully() {

        Customer customer = createCustomer();

        ServiceRequestDTO dto = new ServiceRequestDTO();
        dto.setDescription("AC is not cooling");
        dto.setCategory("AC Repair");

        when(customerRepository.findByEmail("customer@example.com"))
                .thenReturn(Optional.of(customer));

        when(requestRepository.save(any(ServiceRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRequestResponseDTO response =
                requestService.createRequest(dto);

        assertEquals("PENDING", response.getStatus());
        assertEquals(1L, response.getCustomerId());

        verify(requestRepository).save(any(ServiceRequest.class));
    }

    @Test
    void acceptRequestSuccessfully() {

        Business business = createBusiness();
        ServiceRequest request = createRequest(
                createCustomer(), null, null, "PENDING");

        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "business@example.com", null)
        );

        when(businessRepository.findByEmail("business@example.com"))
                .thenReturn(Optional.of(business));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        when(requestRepository.save(any(ServiceRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRequestResponseDTO response =
                requestService.acceptRequest(3L);

        assertEquals("ACCEPTED", response.getStatus());
        assertEquals(2L, response.getBusinessId());
    }

    @Test
    void assignTechnicianSuccessfully() {

        Business business = createBusiness();
        Customer customer = createCustomer();
        Technician technician = createTechnician(business);

        ServiceRequest request = createRequest(
                customer, business, null, "ACCEPTED");

        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "business@example.com", null)
        );

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        when(technicianRepository.findById(4L))
                .thenReturn(Optional.of(technician));

        when(requestRepository.save(any(ServiceRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRequestResponseDTO response =
                requestService.assignTechnician(3L, 4L);

        assertEquals("ASSIGNED", response.getStatus());
        assertEquals(4L, response.getTechnicianId());
    }

    @Test
    void technicianCanStartAssignedRequest() {

        Business business = createBusiness();
        Technician technician = createTechnician(business);

        ServiceRequest request = createRequest(
                createCustomer(), business, technician, "ASSIGNED");

        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "technician@example.com", null)
        );

        when(technicianRepository.findByEmail("technician@example.com"))
                .thenReturn(Optional.of(technician));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        when(requestRepository.save(any(ServiceRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRequestResponseDTO response =
                requestService.updateRequestStatus(3L, "IN_PROGRESS");

        assertEquals("IN_PROGRESS", response.getStatus());
    }

    @Test
    void technicianCanCompleteRequest() {

        Business business = createBusiness();
        Technician technician = createTechnician(business);

        ServiceRequest request = createRequest(
                createCustomer(), business, technician, "IN_PROGRESS");

        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "technician@example.com", null)
        );

        when(technicianRepository.findByEmail("technician@example.com"))
                .thenReturn(Optional.of(technician));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        when(requestRepository.save(any(ServiceRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRequestResponseDTO response =
                requestService.updateRequestStatus(3L, "COMPLETED");

        assertEquals("COMPLETED", response.getStatus());
    }

    @Test
    void technicianCannotSkipStatusProgression() {

        Business business = createBusiness();
        Technician technician = createTechnician(business);

        ServiceRequest request = createRequest(
                createCustomer(), business, technician, "ASSIGNED");

        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(
                "technician@example.com", null)
        );

        when(technicianRepository.findByEmail("technician@example.com"))
                .thenReturn(Optional.of(technician));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> requestService.updateRequestStatus(3L, "COMPLETED")
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());

        verify(requestRepository, never()).save(any());
    }


    @Test
    void businessCannotAcceptAlreadyAcceptedRequest() {

        Business business = createBusiness();

        ServiceRequest request = createRequest(
                createCustomer(), business, null, "ACCEPTED"
        );

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                "business@example.com", null)
        );

        when(businessRepository.findByEmail("business@example.com"))
                .thenReturn(Optional.of(business));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        assertThrows(
                ResponseStatusException.class,
                () -> requestService.acceptRequest(3L)
        );

        verify(requestRepository, never()).save(any());
    }


    @Test
    void businessCannotAssignAnotherBusinessTechnician() {

        Business business = createBusiness();

        Business otherBusiness = new Business();
        otherBusiness.setId(5L);
        otherBusiness.setEmail("other@example.com");
        otherBusiness.setName("Other Services");

        Technician technician = createTechnician(otherBusiness);

        ServiceRequest request = createRequest(
                createCustomer(), business, null, "ACCEPTED"
        );

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                "business@example.com", null)
        );

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        when(technicianRepository.findById(4L))
                .thenReturn(Optional.of(technician));

        assertThrows(
                ResponseStatusException.class,
                () -> requestService.assignTechnician(3L, 4L)
        );

        verify(requestRepository, never()).save(any());
    }


    @Test
    void technicianCannotUpdateAnotherTechniciansRequest() {

        Business business = createBusiness();

        Technician loggedInTechnician = createTechnician(business);

        Technician assignedTechnician = new Technician();
        assignedTechnician.setId(5L);
        assignedTechnician.setEmail("other-tech@example.com");
        assignedTechnician.setName("Soham");
        assignedTechnician.setBusiness(business);

        ServiceRequest request = createRequest(
                createCustomer(), business, assignedTechnician, "ASSIGNED"
        );

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                "technician@example.com", null)
        );

        when(technicianRepository.findByEmail("technician@example.com"))
                .thenReturn(Optional.of(loggedInTechnician));

        when(requestRepository.findById(3L))
                .thenReturn(Optional.of(request));

        assertThrows(
                ResponseStatusException.class,
                () -> requestService.updateRequestStatus(3L, "IN_PROGRESS")
        );

        verify(requestRepository, never()).save(any());
    }


}
