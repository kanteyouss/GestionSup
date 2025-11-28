package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ProduitVentesRepository;
@Service
@RequiredArgsConstructor

public class ProduitVentesService {
    private final ProduitVentesRepository produitVentesRepository;
}
