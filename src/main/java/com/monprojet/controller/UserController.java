
package com.monprojet.controller;

import com.monprojet.models.User;
import com.monprojet.security.Role;
import com.monprojet.service.UserService;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionUserNonTrouve;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam Role role) {
        return userService.register(username, password, role);
    }

    @GetMapping("/all")
    public List<User> obtenirTousUtilisateurs() throws ExceptionUserNonTrouve {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public User obtenirUtilisateurParId(@PathVariable Long id) throws ExceptionUserNonTrouve {
        return userService.findById(id);
    }

    @GetMapping("/username/{username}")
    public User obtenirUtilisateurParNom(@PathVariable String username) throws ExceptionUserNonTrouve {
        return userService.findByUsername(username);
    }

    @PutMapping("/modifier/{id}")
    public User modifierUtilisateur(@PathVariable Long id,
                                   @RequestParam String username,
                                   @RequestParam(required = false) String password,
                                   @RequestParam Role role) throws ExceptionUserNonTrouve {
        return userService.update(id, username, password, role);
    }

    @DeleteMapping("/supprimer/{id}")
    public String supprimerUtilisateur(@PathVariable Long id) throws ExceptionUserNonTrouve {
        return userService.delete(id);
    }

    @GetMapping("/count")
    public Long compterUtilisateurs() throws ExceptionUserNonTrouve {
        return userService.count();
    }
}
