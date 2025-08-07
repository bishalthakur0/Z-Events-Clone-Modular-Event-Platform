package com.zevents.zevents.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import com.zevents.zevents.jwt.JwtRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/api/auth/**", "/api/test/public").permitAll()
                .requestMatchers("/api/test/user").hasAnyRole("USER", "ADMIN", "ORGANIZER")
                .requestMatchers("/api/test/admin").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll()
                .requestMatchers("/api/categories/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/registrations/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.POST, "/api/registrations/**").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/api/registrations/**").hasAnyRole("ADMIN", "ORGANIZER")
                .requestMatchers(HttpMethod.DELETE, "/api/registrations/**").hasAnyRole("ADMIN", "ORGANIZER")
                .requestMatchers(HttpMethod.GET, "/api/ticket-types/**").permitAll()
                .requestMatchers("/api/ticket-types/**").hasAnyRole("ADMIN", "ORGANIZER")
                .requestMatchers(HttpMethod.GET, "/api/orders/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.POST, "/api/orders/**").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/api/orders/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.DELETE, "/api/orders/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.GET, "/api/order-items/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.POST, "/api/order-items/**").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/api/order-items/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.DELETE, "/api/order-items/**").hasAnyRole("ADMIN", "ORGANIZER", "USER")
                .requestMatchers(HttpMethod.GET, "/api/reviews/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/reviews/**").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/api/reviews/**").hasAnyRole("ADMIN", "USER")
                .requestMatchers(HttpMethod.DELETE, "/api/reviews/**").hasAnyRole("ADMIN", "USER")
                .requestMatchers(HttpMethod.GET, "/api/sessions/**").permitAll()
                .requestMatchers("/api/sessions/**").hasAnyRole("ADMIN", "ORGANIZER")
                .requestMatchers("/api/events/**").authenticated()
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}