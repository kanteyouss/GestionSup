package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.FournisseursService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/fournisseurs")
public class FournisseursController {
    private final FournisseursService fournisseurService;
}
