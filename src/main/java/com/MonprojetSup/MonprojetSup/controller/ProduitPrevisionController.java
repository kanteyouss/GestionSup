package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.ProduitPrevisionService;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/produit-prevision")

public class ProduitPrevisionController {
    private final ProduitPrevisionService produitPrevisionService;
}
