package com.utsuk.ems.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager users() {

        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password("{noop}user123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth

        		.requestMatchers("/error").permitAll()
        	    // ADMIN only
        	    .requestMatchers(HttpMethod.POST, "/api/departments/**").hasRole("ADMIN")
        	    .requestMatchers(HttpMethod.PUT, "/api/leaves/*/status").hasRole("ADMIN")


        	    // ADMIN + USER
        	    .requestMatchers(HttpMethod.GET, "/api/departments/**").hasAnyRole("ADMIN","USER")
        	    .requestMatchers("/api/employees/**").hasAnyRole("ADMIN","USER")
        	    .requestMatchers("/api/leaves/**").hasAnyRole("ADMIN","USER")

        	    .anyRequest().authenticated()
        	)

        .httpBasic();

    return http.build();
}
}
