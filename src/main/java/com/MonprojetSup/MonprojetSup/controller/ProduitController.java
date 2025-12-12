package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.Produits.ProduitDTO;
import com.MonprojetSup.MonprojetSup.dto.Produits.ProduitDTOParametre;
import com.MonprojetSup.MonprojetSup.service.ProduitSevice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/produit")
public class ProduitController {
    private final ProduitSevice produitService;

    @PostMapping("/ajouterProduits")
    public ProduitDTOParametre ajouterProduit(@Valid @RequestBody ProduitDTO toDTOParametre) {
        return produitService.create(toDTOParametre);
    }

    @GetMapping("/afficherProduits")
    public List<ProduitDTOParametre> obtenirTousProduits() {
        return produitService.findAll();
    }

    @GetMapping("/afficherProduitParId/{id}")
    public ProduitDTOParametre obtenirProduitParId(@PathVariable Long id) {
        return produitService.findById(id);
    }

    @PutMapping("/modifier/{id}")
    public ProduitDTOParametre modifierProduit(@PathVariable Long id,
                                     @Valid @RequestBody ProduitDTO dto) {
        return produitService.update(id, dto);
    }

    @DeleteMapping("/supprimerProduit/{id}")
    public ProduitDTOParametre supprimerProduit(@PathVariable Long id) {
        return produitService.delete(id);
    }

    @PostMapping("/pageProduit")
    public List<ProduitDTOParametre> obtenirProduitsParPage(@RequestParam int page, @RequestParam int size) {
        return produitService.findPage(page, size);
    }

    @GetMapping("/countProducts")
    public Long compterProduits() {
        return produitService.countProducts();
    }
}
