
package com.example.ecommerce.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.ecommerce.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    // 1. Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. Authentication Provider
    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    // 3. Authentication Manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    // 4. Security Filter Chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authenticationProvider(authenticationProvider())

            .httpBasic(httpBasic -> {})

            .authorizeHttpRequests(auth -> auth

                // ADMIN access
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/vendors/**").hasRole("ADMIN")

                // Customer registration is public
                .requestMatchers("/customers/register").permitAll()

                // Other customer operations are ADMIN-only
                .requestMatchers("/customers", "/customers/**").hasRole("ADMIN")
                // Customer and ADMIN product browsing
                .requestMatchers(
                    "/products/available",
                    "/products/active",
                    "/products/search"
                ).hasAnyRole("CUSTOMER", "ADMIN")

                // Product details
                .requestMatchers(HttpMethod.GET, "/products/*")
                    .hasAnyRole("CUSTOMER", "ADMIN", "VENDOR")

                // Product management
                .requestMatchers("/products/**")
                    .hasAnyRole("VENDOR", "ADMIN")

                // All remaining endpoints require authentication
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
