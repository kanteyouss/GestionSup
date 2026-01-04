package com.MonprojetSup.MonprojetSup.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final CustomerUserDetails customerUserDetails;


    public SecurityConfig(CustomerUserDetails customerUserDetails) {
        this.customerUserDetails = customerUserDetails;
    }

    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
        return httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // Routes publiques (consultation uniquement)
                        .requestMatchers("/api/categories/**",
                                "/api/produit/**",
                                "/api/historique-ventes/**",
                                "/api/prevision-demande/**").permitAll()

                        // Routes d'inscription publiques (création de compte)
                        .requestMatchers("/api/fournisseurs/register").permitAll()
                        .requestMatchers("/api/responsable-stocks/ajouter").permitAll()

                        // Routes fournisseurs - accessibles par ADMIN et FOURNISSEUR
                        .requestMatchers("/api/fournisseurs/**").hasAnyRole("ADMIN", "FOURNISSEUR")

                        // Routes responsable stock - accessibles par ADMIN et RESPONSABLE_STOCK
                        .requestMatchers("/api/responsable-stocks/**").hasAnyRole("ADMIN", "RESPONSABLE_STOCK")

                        // Routes users - accessibles par USER et ADMIN
                        .requestMatchers("/api/users/**").hasAnyRole("USER","ADMIN")

                        // Toutes les autres routes nécessitent une authentification
                        .anyRequest().authenticated()
                )
                .userDetailsService(customerUserDetails)
                .formLogin(form -> form
                    .defaultSuccessUrl("/swagger-ui.html", true)
                    .permitAll())
                .build();
    }
}