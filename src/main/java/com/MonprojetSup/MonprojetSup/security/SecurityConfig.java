package com.MonprojetSup.MonprojetSup.security;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {
    private CustomerUserDetails customerUserDetails;

    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/categories/**").permitAll()
                        .requestMatchers("/api/produit/**").permitAll()
                        .requestMatchers("/api/historique-ventes/**").permitAll()
                        .requestMatchers("/api/fournisseurs/**").permitAll()
                        .requestMatchers("/api/prevision-demande/**").permitAll()
                        .requestMatchers("/api/users/**").hasAnyRole("USER","ADMIN")
                        .anyRequest().authenticated()
                )
                .userDetailsService(customerUserDetails)
                .formLogin(form -> form.permitAll());

        return httpSecurity.build();
    }
}

