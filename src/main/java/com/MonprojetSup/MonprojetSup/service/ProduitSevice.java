package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ProduitsRepository;

@Service
@RequiredArgsConstructor
public class ProduitSevice {
    private final ProduitsRepository produitRepository;
}
