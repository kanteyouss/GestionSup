package com.monprojet.service;

import com.monprojet.models.User;
import com.monprojet.repository.UserRepository;
import com.monprojet.security.Role;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionUserNonTrouve;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public User register(String username, String password, Role role) {
        User user = new User();
        user.setUsername(username);
        //user.setPassword(password));
        user.setPassword(encoder.encode(password));
        user.setRole(role);
        return userRepository.save(user);
    }

    public List<User> findAll() throws ExceptionUserNonTrouve {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur trouvé");
        }
        return users;
    }

    public User findById(Long id) throws ExceptionUserNonTrouve {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur correspondant à l'ID " + id);
        }
        return userOptional.get();
    }

    public User findByUsername(String username) throws ExceptionUserNonTrouve {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur correspondant au nom d'utilisateur " + username);
        }
        return userOptional.get();
    }

    public User update(Long id, String username, String password, Role role) throws ExceptionUserNonTrouve {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur correspondant à l'ID " + id);
        }
        
        User user = userOptional.get();
        user.setUsername(username);
        if (password != null && !password.isEmpty()) {
            user.setPassword(encoder.encode(password));
        }
        user.setRole(role);
        return userRepository.save(user);
    }

    public String delete(Long id) throws ExceptionUserNonTrouve {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur correspondant à l'ID " + id);
        }
        userRepository.delete(userOptional.get());
        return "Utilisateur supprimé avec succès";
    }

    public Long count() throws ExceptionUserNonTrouve {
        Long count = userRepository.count();
        if (count == 0) {
            throw new ExceptionUserNonTrouve("Aucun utilisateur trouvé");
        }
        return count;
    }
}
