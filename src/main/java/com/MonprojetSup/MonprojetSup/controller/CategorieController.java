package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.CategorieDTO;
import com.MonprojetSup.MonprojetSup.dto.CategorieDTOSansDate;
import com.MonprojetSup.MonprojetSup.entity.Categories;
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
    public List<CategorieDTO> afficherCategorie(){
        return categorieService.afficherCategorie();
    }

    @PostMapping("/afficherCategorieParPage")
    public Page<CategorieDTO> afficherCategorieParPage(@RequestParam int page, @RequestParam int size){
        return categorieService.afficherCategorieParPage(page, size);
    }

    @GetMapping("/afficherCategorieParId/{NomCategorie}")
    public List<CategorieDTO> afficherCategorieParNom(@PathVariable String NomCategorie){
        return categorieService.afficherCategorieParNom(NomCategorie);
    }

    @DeleteMapping("/supprimerCategorie/{idCategorie}")
    public String supprimerCategorie(@PathVariable Long idCategorie) {
        return categorieService.supprimerCategorieParID(idCategorie);
    }

    @PutMapping("/modifierCategorie/{idCategorie}")
    public CategorieDTO modifierCategorie(@PathVariable Long idCategorie, @Valid @RequestBody CategorieDTOSansDate categorieDTOSansDate) {
        return categorieService.modifierCategorie(idCategorie, categorieDTOSansDate);
    }
    @GetMapping("/countCategories")
    public Long countCategories() {
        return categorieService.countCategories();
    }
    @GetMapping("/trierCategorieRecent")
    public List<CategorieDTO> trierCategorieRecent() {
        return categorieService.trierCategorieRecent();
    }
}
