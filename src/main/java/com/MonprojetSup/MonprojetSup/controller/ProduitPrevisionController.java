package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO.ProduitPrevisionDTO;
import com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO.ProduitPrevisionDTO2;
import com.MonprojetSup.MonprojetSup.service.ProduitPrevisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/produit-prevision")
public class ProduitPrevisionController {
    private final ProduitPrevisionService produitPrevisionService;

    @PostMapping("/create")
    public ProduitPrevisionDTO2 creerProduitPrevision(@Valid @RequestBody ProduitPrevisionDTO dto) {
        return produitPrevisionService.create(dto);
    }

    @GetMapping("/all")
    public List<ProduitPrevisionDTO2> obtenirTousProduitPrevisions() {
        return produitPrevisionService.findAll();
    }

    @GetMapping("/{id}")
    public ProduitPrevisionDTO2 obtenirProduitPrevisionParId(@PathVariable Long id) {
        return produitPrevisionService.findById(id);
    }

    @PutMapping("/update/{id}")
    public ProduitPrevisionDTO2 modifierProduitPrevision(@PathVariable Long id, @Valid @RequestBody ProduitPrevisionDTO dto) {
        return produitPrevisionService.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public ProduitPrevisionDTO2 supprimerProduitPrevision(@PathVariable Long id) {
        return produitPrevisionService.delete(id);
    }

    @GetMapping("/page")
    public List<ProduitPrevisionDTO2> obtenirProduitPrevisionsParPage(@RequestParam int page, @RequestParam int size) {
        return produitPrevisionService.findPage(page, size).getContent();
    }
}
