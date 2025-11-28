package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.PrevisonDemandeService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/prevision-demande")
public class PrevisonDemandeController {
    private final PrevisonDemandeService previsionDemandeService;
}
