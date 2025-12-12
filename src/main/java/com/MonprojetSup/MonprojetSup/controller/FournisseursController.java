package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.FournisseurDTO;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionFournisseurNonTrouve;
import com.MonprojetSup.MonprojetSup.service.FournisseursService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/fournisseurs")
public class FournisseursController {
    private final FournisseursService fournisseurService;

    @PostMapping("/ajouter")
    public FournisseurDTO ajouterFournisseur(@Valid @RequestBody FournisseurDTO dto) {
        return fournisseurService.create(dto);
    }

    @GetMapping("/all")
    public List<FournisseurDTO> obtenirTousFournisseurs() throws ExceptionFournisseurNonTrouve {
        return fournisseurService.findAll();
    }

    @GetMapping("/{id}")
    public FournisseurDTO obtenirFournisseurParId(@PathVariable Long id) throws ExceptionFournisseurNonTrouve {
        return fournisseurService.findById(id);
    }

    @PutMapping("/modifier/{id}")
    public FournisseurDTO modifierFournisseur(@PathVariable Long id, @Valid @RequestBody FournisseurDTO dto) throws ExceptionFournisseurNonTrouve {
        return fournisseurService.update(id, dto);
    }

    @DeleteMapping("/supprimer/{id}")
    public String supprimerFournisseur(@PathVariable Long id) throws ExceptionFournisseurNonTrouve {
        return fournisseurService.delete(id);
    }

    @PostMapping("/page")
    public List<FournisseurDTO> obtenirFournisseursParPage(@RequestParam int page, @RequestParam int size) throws ExceptionFournisseurNonTrouve {
        return fournisseurService.findPage(page, size);
    }

    @GetMapping("/count")
    public Long compterFournisseurs() throws ExceptionFournisseurNonTrouve {
        return fournisseurService.count();
    }
}
