package org.mushi001.studentmanagement.Security;



import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.AuthenticationProvider;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;

import org.springframework.web.cors.CorsConfigurationSource;

import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import org.mushi001.studentmanagement.Security.AdminDetailsService;



import java.util.Arrays;

import java.util.List;



@Configuration

@EnableWebSecurity

@EnableMethodSecurity

public class SecurityConfig {



    private final StudentDetailsService studentDetailsService;

    private final AdminDetailsService adminDetailsService;

    private final JwtService jwtService;



    public SecurityConfig(StudentDetailsService studentDetailsService,

                          AdminDetailsService adminDetailsService,

                          JwtService jwtService) {

        this.studentDetailsService = studentDetailsService;

        this.jwtService = jwtService;

        this.adminDetailsService = adminDetailsService;

    }



    @Bean

    public JwtAuthFilter jwtAuthFilter() {

        return new JwtAuthFilter(jwtService, studentDetailsService);

    }





    @Bean

    public BCryptPasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }



    @Bean

    public AuthenticationProvider studentAuthenticationProvider() {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService(studentDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;

    }



    @Bean

    public AuthenticationProvider adminAuthenticationProvider() {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService(adminDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;

    }



    @Bean

    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {

        return config.getAuthenticationManager();

    }



    @Bean

    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("*")); // In production, specify actual origins

        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        configuration.setAllowedHeaders(List.of("*"));

        configuration.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;

    }



    @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);

        http.csrf(csrf -> csrf.disable());

        http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));



        http.authorizeHttpRequests(auth -> auth

                // Public endpoints

                .requestMatchers("/auth/login", "/auth/create-admin",

                        "/swagger-ui/**",

                        "/swagger-ui.html",

                        "/v3/api-docs/**").permitAll()

                // Role-protected endpoints

                .requestMatchers("/admin/**").permitAll()

                .requestMatchers("/student/**").permitAll()

                // Everything else requires authentication

                .anyRequest().authenticated()

        );



        // Register both authentication providers

        http.authenticationProvider(studentAuthenticationProvider());

        http.authenticationProvider(adminAuthenticationProvider());



        return http.build();

    }

}

