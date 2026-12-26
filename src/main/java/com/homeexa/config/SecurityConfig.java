package com.homeexa.config;

import com.homeexa.repository.UserRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UserRepository users) {
        return username -> users.findByEmail(username).map(u -> User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).disabled(!u.isEnabled()).build()).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a -> a.requestMatchers("/", "/services/**", "/register", "/login", "/css/**", "/js/**", "/images/**").permitAll().requestMatchers("/admin/**").hasRole("ADMIN").requestMatchers("/provider/**").hasRole("PROVIDER").requestMatchers("/customer/**", "/bookings/**").hasRole("CUSTOMER").anyRequest().authenticated()).formLogin(f -> f.loginPage("/login").defaultSuccessUrl("/dashboard", true).permitAll()).logout(l -> l.logoutSuccessUrl("/").permitAll()).exceptionHandling(e -> e.accessDeniedPage("/access-denied"));
        return http.build();
    }
}
