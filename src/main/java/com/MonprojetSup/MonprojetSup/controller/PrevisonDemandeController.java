package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.previsionDemade.PrevisionDemandeDTO2;
import com.MonprojetSup.MonprojetSup.dto.previsionDemade.PrevisonDemandeDTO;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionProduitNonTrouve;
import com.MonprojetSup.MonprojetSup.service.PrevisonDemandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/prevision-demande")
public class PrevisonDemandeController {
    private final PrevisonDemandeService previsionDemandeService;

    @PostMapping("/ajouter")
    public PrevisionDemandeDTO2 ajouterPrevisionDemande(@Valid @RequestBody PrevisonDemandeDTO dto) {
        return previsionDemandeService.ajouterPrevisionDemande(dto);
    }

    @GetMapping("/obtenirToutesPrevisionsDemandes")
    public List<PrevisionDemandeDTO2> obtenirToutesPrevisionsDemandes() throws ExceptionProduitNonTrouve {
        return previsionDemandeService.AffcherPrevisionDemande();
    }

    @GetMapping("/obtenirPrevisionDemandeParId/{id}")
    public PrevisionDemandeDTO2 obtenirPrevisionDemandeParId(@PathVariable Long id) throws ExceptionProduitNonTrouve {
        return previsionDemandeService.AffcherPrevisionDemandeParID(id);
    }

    @PutMapping("/modifier/{id}")
    public PrevisonDemandeDTO modifierPrevisionDemande(@PathVariable Long id, @Valid @RequestBody PrevisonDemandeDTO dto) throws ExceptionProduitNonTrouve {
        return previsionDemandeService.update(id, dto);
    }

    @DeleteMapping("/supprimer/{id}")
    public String supprimerPrevisionDemande(@PathVariable Long id) throws ExceptionProduitNonTrouve {
        return previsionDemandeService.delete(id);
    }

    @PostMapping("/page")
    public Page<PrevisionDemandeDTO2> obtenirPrevisionsDemandesParPage(@RequestParam int page, @RequestParam int size) throws ExceptionProduitNonTrouve {
        return previsionDemandeService.AfficherPagePrevisionDemade(page, size);
    }
}
