package com.MonprojetSup.MonprojetSup.service;

import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.FournisseursRepository;

@Service
public class FournisseursService {
    private final FournisseursRepository fournisseursRepository;
    public FournisseursService(FournisseursRepository fournisseursRepository){
        this.fournisseursRepository=fournisseursRepository;
    }
}
