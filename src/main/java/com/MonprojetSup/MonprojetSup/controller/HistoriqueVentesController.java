package com.MonprojetSup.MonprojetSup.controller;
import com.MonprojetSup.MonprojetSup.dto.HistoriqueVentesDTO;
import com.MonprojetSup.MonprojetSup.dto.HistoriqueVentesDTO2;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionHistoriqueVenteNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionProduitNonTrouve;
import com.MonprojetSup.MonprojetSup.service.HistoriqueVentesService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/historique-ventes")
public class HistoriqueVentesController {
    private final HistoriqueVentesService historiqueVentesService;

    @PostMapping("/ajouterHistoriqueVente")
    public HistoriqueVentesDTO2 ajouterHistoriqueVente(@Valid @RequestBody HistoriqueVentesDTO dto) throws ExceptionProduitNonTrouve {
        return historiqueVentesService.ajouterHistoriqueVente(dto);
    }

    @GetMapping("/obtenirTousLesHistoriquesVentes")
    public List<HistoriqueVentesDTO2> obtenirTousLesHistoriquesVentes() throws ExceptionHistoriqueVenteNonTrouve {
        return historiqueVentesService.obtenirTousLesHistoriquesVentes();
    }

    @GetMapping("/obtenirHistoriqueVenteParId/{id}")
    public HistoriqueVentesDTO2 obtenirHistoriqueVenteParId(@PathVariable Long id) throws ExceptionHistoriqueVenteNonTrouve {
        return historiqueVentesService.obtenirHistoriqueVenteParId(id);
    }

    @PutMapping("/modifierHistoriqueVente/{id}")
    public HistoriqueVentesDTO2 modifierHistoriqueVente(@PathVariable Long id, @Valid @RequestBody HistoriqueVentesDTO dto) throws ExceptionHistoriqueVenteNonTrouve, ExceptionProduitNonTrouve {
        return historiqueVentesService.modifierHistoriqueVente(id, dto);
    }

    @DeleteMapping("/supprimerHistoriqueVente/{id}")
    public String supprimerHistoriqueVente(@PathVariable Long id) throws ExceptionHistoriqueVenteNonTrouve {
        return historiqueVentesService.supprimerHistoriqueVente(id);
    }

    @GetMapping("/obtenirHistoriquesVentesParPage")
    public Page<HistoriqueVentesDTO2> obtenirHistoriquesVentesParPage(@RequestParam int page, @RequestParam int size) throws ExceptionHistoriqueVenteNonTrouve {
        return historiqueVentesService.obtenirHistoriquesVentesParPage(page, size);
    }

    @GetMapping("/compterHistoriquesVentes")
    public Long compterHistoriquesVentes() throws ExceptionHistoriqueVenteNonTrouve {
        return historiqueVentesService.compterHistoriquesVentes();
    }
}
