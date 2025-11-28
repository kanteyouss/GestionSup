package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.repository.HistoriqueVentesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HistoriqueVentesService {
    private final HistoriqueVentesRepository historiqueVentesRepository;
}
