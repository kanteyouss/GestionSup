package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.CommandeRepository;

@RequiredArgsConstructor
@Service
public class CommandeService {
    private final CommandeRepository commandeRepository;
}
