package com.monprojet.security;

import com.monprojet.repository.UserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.monprojet.models.User;
@Service
//@RequiredArgsConstructor
//@NoArgsConstructor
public class CustomerUserDetails  implements  UserDetailsService{
    private UserRepository userRepository;
    public CustomerUserDetails (UserRepository userRepository){
        userRepository=this.userRepository;

    }
    @Override
    public UserDetails loadUserByUsername(String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(()->new RuntimeException("dv"));
        return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();

    }
}
