package com.example.finopscostservice; // <-- change to your real package

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // H2 console needs special handling
                .csrf(csrf -> csrf.disable()) // disable CSRF for our API
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin()) // allow H2 console
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/actuator/health").permitAll()
                        // READ: allow VIEWER and ADMIN
                        .requestMatchers(HttpMethod.GET, "/api/cost-records/**")
                        .hasAnyRole("VIEWER", "ADMIN")

                        // WRITE: only ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/cost-records/**")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/cost-records/**")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/cost-records/**")
                        .hasRole("ADMIN")

                        // other endpoints (like metrics)
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); // Basic Auth

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails viewer = User.withDefaultPasswordEncoder()
                .username("viewer")
                .password("viewer")
                .roles("VIEWER")
                .build();

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(viewer, admin);
    }
}
