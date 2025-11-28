package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.HistoriqueVentesService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/historique-ventes")


public class HistoriqueVentesController {
    private final HistoriqueVentesService historiqueVentesService;
}
