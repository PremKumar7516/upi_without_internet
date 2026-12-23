package com.demo.upimesh.config;

import com.demo.upimesh.model.AppUser;
import com.demo.upimesh.model.AppUserRepository;
import com.demo.upimesh.service.UserRegistrationService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // 1. Password hashing
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. Load registered users from the database
    @Bean
    public UserDetailsService userDetailsService(
            AppUserRepository userRepository) {

        return username -> {
            AppUser appUser = userRepository.findByUsername(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found"));

            return User.withUsername(appUser.getUsername())
                    .password(appUser.getPasswordHash())
                    .roles("USER")
                    .build();
        };
    }

    // 3. Configure authentication and access rules
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/register", "/error").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    // 4. Create the predefined demo user
    @Bean
    public org.springframework.boot.CommandLineRunner createDemoUser(
            UserRegistrationService registrationService,
            AppUserRepository userRepository) {

        return args -> {
            if (!userRepository.existsByUsername("demo")) {
                registrationService.register(
                        "demo",
                        "demo@upi-mesh.local",
                        "Demo@12345"
                );

                System.out.println("Demo login account created.");
            }
        };
    }
}