package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.repository.ProduitPrevisionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProduitPrevisionService {
    private final ProduitPrevisionRepository produitPrevisionRepository;
}
