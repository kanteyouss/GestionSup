package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.ResponsableStocksDTO;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionResponsableStockNonTrouve;
import com.MonprojetSup.MonprojetSup.service.ResponsableStocksService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/responsable-stocks")
public class ResponsableStocksController {
    private final ResponsableStocksService responsableStocksService;

    @PostMapping("/ajouter")
    public ResponsableStocksDTO ajouterResponsableStock(@Valid @RequestBody ResponsableStocksDTO dto) {
        return responsableStocksService.create(dto);
    }

    @GetMapping("/all")
    public List<ResponsableStocksDTO> obtenirTousResponsablesStocks() throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.findAll();
    }

    @GetMapping("/{id}")
    public ResponsableStocksDTO obtenirResponsableStockParId(@PathVariable Long id) throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.findById(id);
    }

    @PutMapping("/modifier/{id}")
    public ResponsableStocksDTO modifierResponsableStock(@PathVariable Long id, @Valid @RequestBody ResponsableStocksDTO dto) throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.update(id, dto);
    }

    @DeleteMapping("/supprimer/{id}")
    public String supprimerResponsableStock(@PathVariable Long id) throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.delete(id);
    }

    @PostMapping("/page")
    public List<ResponsableStocksDTO> obtenirResponsablesStocksParPage(@RequestParam int page, @RequestParam int size) throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.findPage(page, size);
    }

    @GetMapping("/count")
    public Long compterResponsablesStocks() throws ExceptionResponsableStockNonTrouve {
        return responsableStocksService.count();
    }
}
