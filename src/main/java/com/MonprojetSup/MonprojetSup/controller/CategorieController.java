package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.Categorie.CategorieDTO;
import com.MonprojetSup.MonprojetSup.dto.Categorie.CategorieDTOSansDate;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionCategorieNonTrouve;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

import org.springframework.web.bind.annotation.*;
import com.MonprojetSup.MonprojetSup.service.CategorieService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategorieController {
    private final CategorieService categorieService;

    @PostMapping("/ajouterCategorie")
    public CategorieDTO ajouterCategorie(@Valid @RequestBody CategorieDTOSansDate categorieDTOSansDate) {
        return categorieService.ajouterCategorie(categorieDTOSansDate);
    }

    @GetMapping("/afficherCategorie")
    public List<CategorieDTO> obtenirToutesCategories() throws ExceptionCategorieNonTrouve {
        return categorieService.afficherCategorie();
    }

    @PostMapping("/afficherCategorieParPage")
    public Page<CategorieDTO> obtenirCategoriesParPage(@RequestParam int page, @RequestParam int size) throws ExceptionCategorieNonTrouve{
        return categorieService.afficherCategorieParPage(page, size);
    }

    @GetMapping("/afficherCategorieParId/{NomCategorie}")
    public List<CategorieDTO> obtenirCategorieParNom(@PathVariable String NomCategorie)throws ExceptionCategorieNonTrouve{
        return categorieService.afficherCategorieParNom(NomCategorie);
    }

    @DeleteMapping("/supprimerCategorie/{idCategorie}")
    public String supprimerCategorie(@PathVariable Long idCategorie)throws ExceptionCategorieNonTrouve {
        return categorieService.supprimerCategorieParID(idCategorie);
    }

    @PutMapping("/modifierCategorie/{idCategorie}")
    public CategorieDTO modifierCategorie(@PathVariable Long idCategorie, @Valid @RequestBody CategorieDTOSansDate categorieDTOSansDate) throws ExceptionCategorieNonTrouve{
        return categorieService.modifierCategorie(idCategorie, categorieDTOSansDate);
    }

    @GetMapping("/countCategories")
    public Long compterCategories()throws ExceptionCategorieNonTrouve {
        return categorieService.countCategories();
    }

    @GetMapping("/trierCategorieRecent")
    public List<CategorieDTO> obtenirCategoriesRecentes()throws ExceptionCategorieNonTrouve {
        return categorieService.trierCategorieRecent();
    }
}
