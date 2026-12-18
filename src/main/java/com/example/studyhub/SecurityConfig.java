package com.example.studyhub;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/studyhub", "/willkommen")
                .permitAll()

                .requestMatchers("/css/**", "/images/**")
                .permitAll()

                .requestMatchers("/kurse/**")
                .permitAll()

                .requestMatchers("/admin", "/admin/**")
                .hasRole("ADMIN")

                .requestMatchers("/student")
                .hasRole("STUDENT")

                .requestMatchers("/notizen/**")
                .hasAnyRole("STUDENT", "ADMIN")

                .requestMatchers("/admin")
                .hasRole("ADMIN")

                .anyRequest()
                .authenticated()
        );

        http.formLogin(login -> login
                .loginPage("/login")
                .defaultSuccessUrl("/start", true)
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );

        return http.build();
    }
    @Bean
    public UserDetailsService  userDetailsService(PasswordEncoder encoder) {
        UserDetails Ali = User.withUsername("Ali").
                password(encoder.encode("java123")).roles("USER").build();
        UserDetails Younes = User.withUsername("Younes").
                password(encoder.encode("lernen123")).roles("STUDENT").build();
        UserDetails admin = User.withUsername("admin").
                password(encoder.encode("admin123")).roles("ADMIN").build();
        return new InMemoryUserDetailsManager(Ali,Younes, admin);
    }

}