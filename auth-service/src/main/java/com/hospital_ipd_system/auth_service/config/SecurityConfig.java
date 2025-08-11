package com.hospital_ipd_system.auth_service.config;

import com.hospital_ipd_system.auth_service.entities.User;
import com.hospital_ipd_system.auth_service.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private static final Logger logger = LoggerFactory.getLogger(SecurityConfig.class);

    @Autowired
    private UserRepository userRepository;

    // Step 1: Create UserDetailsService
    @Bean
    public UserDetailsService userDetailsService() {
        logger.info("Configuring UserDetailsService");
        return username -> {
            logger.debug("Loading user by username: {}", username);

            User user = userRepository.findByEmail(username)
                    .orElseThrow(() -> {
                        logger.warn("User not found: {}", username);
                        return new UsernameNotFoundException("User not found: " + username);
                    });

            logger.info("User found: {} with role: {} with password {}", username, user.getRole(), user.getPassword());

            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .roles(user.getRole().name()) // e.g. "ADMIN", "STAFF", "PATIENT"
                    .build();
        };
    }

    // Step 2: Create Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        logger.info("Configuring BCrypt password encoder");
        return new BCryptPasswordEncoder();
    }

    // Step 3: Create DaoAuthenticationProvider (this prevents circular dependency)
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        logger.info("Configuring DaoAuthenticationProvider");
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    // Step 4: Create AuthenticationManager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        logger.info("Configuring AuthenticationManager");
        return config.getAuthenticationManager();
    }

    // Step 5: Configure Security Filter Chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        logger.info("Configuring Security Filter Chain");

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/public/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll() // If using H2 for testing

                        // Role-based access control
//                        .requestMatchers("/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
//
//                        .requestMatchers("/staff/**").hasAnyRole("ADMIN")
//                        .requestMatchers("/api/staff/**").hasAnyRole("ADMIN")
//
//                        .requestMatchers("/patient/**").hasAnyRole("ADMIN", "STAFF", "PATIENT")
//                        .requestMatchers("/api/patient/**").hasAnyRole("ADMIN", "STAFF", "PATIENT")

                        // All other requests must be authenticated
                        .anyRequest().authenticated()
                )
                // Use the custom authentication provider
                .authenticationProvider(authenticationProvider())

                // For now using HTTP Basic (you can replace this with JWT later)
                .httpBasic(basic -> basic.realmName("Hospital IPD System"));


        logger.info("Security configuration completed successfully");
        return http.build();
    }
}
