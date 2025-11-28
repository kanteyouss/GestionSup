package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.CommandeService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/commandes")
public class CommandesController {
    private final CommandeService commandesService;
}
