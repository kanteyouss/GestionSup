package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.PrevisonDemandeRepository;

@Service
@RequiredArgsConstructor
public class PrevisonDemandeService {
    private final PrevisonDemandeRepository previsionDemandeRepository;
}
