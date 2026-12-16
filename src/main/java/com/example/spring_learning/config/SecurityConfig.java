
package com.example.spring_learning.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import com.example.spring_learning.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .exceptionHandling(exception ->
                exception.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))

            .authorizeHttpRequests(auth -> auth

                // Login and registration
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers(HttpMethod.POST,
                    "/customers", "/businesses").permitAll()

                .requestMatchers(HttpMethod.POST, "/technicians")
                    .hasRole("BUSINESS")

                // Customer administration
                .requestMatchers(
                    "/customers/page",
                    "/customers/search",
                    "/customers/search/page"
                ).hasRole("ADMIN")

                // Technician directory: customers and businesses can browse
                .requestMatchers(HttpMethod.GET,
                    "/technicians/all",
                    "/technicians/search"
                ).hasAnyRole("CUSTOMER", "BUSINESS", "ADMIN")

                // Business directory: customers and businesses can browse
                .requestMatchers(HttpMethod.GET,
                    "/businesses",
                    "/businesses/search"
                ).hasAnyRole("CUSTOMER", "BUSINESS", "ADMIN")

                // Customer profile operations
                .requestMatchers("/customers/**").hasRole("CUSTOMER")


                .requestMatchers(HttpMethod.GET, "/technicians/my")
                 .hasRole("BUSINESS")

                // Technician profile operations
                .requestMatchers("/technicians/**").hasRole("TECHNICIAN")

                // Business profile operations
                .requestMatchers("/businesses/**").hasAnyRole("BUSINESS", "ADMIN")

                .requestMatchers(HttpMethod.POST, "/service-requests")
                    .hasRole("CUSTOMER")

                .requestMatchers(HttpMethod.GET, "/service-requests/my")
                    .hasRole("CUSTOMER")

                .requestMatchers(HttpMethod.GET, "/service-requests/{id}")
                    .hasRole("CUSTOMER")

                .requestMatchers(HttpMethod.GET,
                    "/service-requests",
                    "/service-requests/status/**",
                    "/service-requests/category/**"
                ).hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET,
                        "/service-requests/business/pending")
                    .hasRole("BUSINESS")

                .requestMatchers(HttpMethod.PATCH,
                        "/service-requests/*/accept",
                        "/service-requests/*/assign/*")
                    .hasRole("BUSINESS")

                .requestMatchers(HttpMethod.PATCH,
                        "/service-requests/*/status")
                    .hasRole("TECHNICIAN")
                
                // Other authenticated endpoints
                .anyRequest().authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
