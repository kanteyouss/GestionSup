package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.CommandeDTO;
import com.MonprojetSup.MonprojetSup.dto.CommandeDTO2;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionCommandeNonTrouve;
import com.MonprojetSup.MonprojetSup.service.CommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/commandes")
public class CommandesController {
    private final CommandeService commandeService;

    @PostMapping("/ajouter")
    public CommandeDTO2 ajouterCommande(@Valid @RequestBody CommandeDTO dto) {
        return commandeService.create(dto);
    }

    @GetMapping("/all")
    public List<CommandeDTO2> obtenirToutesCommandes() throws ExceptionCommandeNonTrouve {
        return commandeService.findAll();
    }

    @GetMapping("/{id}")
    public CommandeDTO2 obtenirCommandeParId(@PathVariable Long id) throws ExceptionCommandeNonTrouve {
        return commandeService.findById(id);
    }

    @PutMapping("/modifier/{id}")
    public CommandeDTO2 modifierCommande(@PathVariable Long id, @Valid @RequestBody CommandeDTO dto) throws ExceptionCommandeNonTrouve {
        return commandeService.update(id, dto);
    }

    @DeleteMapping("/supprimer/{id}")
    public String supprimerCommande(@PathVariable Long id) throws ExceptionCommandeNonTrouve {
        return commandeService.delete(id);
    }

    @PostMapping("/page")
    public List<CommandeDTO2> obtenirCommandesParPage(@RequestParam int page, @RequestParam int size) throws ExceptionCommandeNonTrouve {
        return commandeService.findPage(page, size).getContent();
    }

    @GetMapping("/count")
    public Long compterCommandes() throws ExceptionCommandeNonTrouve {
        return commandeService.count();
    }
}
