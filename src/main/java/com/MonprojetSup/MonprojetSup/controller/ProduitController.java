package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.ProduitSevice;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/produit")
public class ProduitController {
    private final ProduitSevice produitService;

}
