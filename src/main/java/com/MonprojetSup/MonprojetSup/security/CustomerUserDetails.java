package com.MonprojetSup.MonprojetSup.security;

import com.MonprojetSup.MonprojetSup.entity.User;
import com.MonprojetSup.MonprojetSup.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class CustomerUserDetails implements UserDetailsService {
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Chargement de l'utilisateur: {}", username);

        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> {
                return new UsernameNotFoundException("Utilisateur non trouvé: " + username);
            });

        log.debug("Utilisateur trouvé: {} avec rôle {}", user.getUsername(), user.getRole());

        return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }
}

