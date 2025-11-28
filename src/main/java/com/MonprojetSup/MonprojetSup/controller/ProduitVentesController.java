package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.service.ProduitVentesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/produit-ventes")
public class ProduitVentesController {
    private final ProduitVentesService produitVentesService;
}
