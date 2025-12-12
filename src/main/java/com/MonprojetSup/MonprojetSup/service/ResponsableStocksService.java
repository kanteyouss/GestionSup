package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionResponsableStockNonTrouve;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ResponsableStocksRepository;
import com.MonprojetSup.MonprojetSup.entity.ResponsableStocks;
import com.MonprojetSup.MonprojetSup.dto.ResponsableStocksDTO;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResponsableStocksService {
    private final ResponsableStocksRepository responsableStocksRepository;

    private ResponsableStocksDTO toDTO(ResponsableStocks r) {
        if (r == null) return null;
        return new ResponsableStocksDTO(r.getIdResponsable(), r.getNomResponsable(), r.getEmailResponsable());
    }

    private ResponsableStocks toEntity(ResponsableStocksDTO dto) {
        ResponsableStocks r = new ResponsableStocks();
        r.setIdResponsable(dto.getIdResponsable());
        r.setNomResponsable(dto.getNomResponsable());
        r.setEmailResponsable(dto.getEmailResponsable());
        return r;
    }

    public ResponsableStocksDTO create(ResponsableStocksDTO dto) {
        ResponsableStocks r = toEntity(dto);
        ResponsableStocks saved = responsableStocksRepository.save(r);
        return toDTO(saved);
    }

    public List<ResponsableStocksDTO> findAll() throws ExceptionResponsableStockNonTrouve {
        List<ResponsableStocks> responsables = responsableStocksRepository.findAll();
        if (responsables.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé");
        }
        return responsables.stream().map(this::toDTO).toList();
    }

    public ResponsableStocksDTO findById(Long id) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        return toDTO(responsableOptional.get());
    }

    public ResponsableStocksDTO update(Long id, ResponsableStocksDTO dto) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        
        ResponsableStocks r = responsableOptional.get();
        r.setNomResponsable(dto.getNomResponsable());
        r.setEmailResponsable(dto.getEmailResponsable());
        ResponsableStocks saved = responsableStocksRepository.save(r);
        return toDTO(saved);
    }

    public String delete(Long id) throws ExceptionResponsableStockNonTrouve {
        Optional<ResponsableStocks> responsableOptional = responsableStocksRepository.findById(id);
        if (responsableOptional.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock correspondant à l'ID " + id);
        }
        responsableStocksRepository.delete(responsableOptional.get());
        return "Responsable de stock supprimé avec succès";
    }

    public List<ResponsableStocksDTO> findPage(int page, int size) throws ExceptionResponsableStockNonTrouve {
        PageRequest pr = PageRequest.of(page, size);
        Page<ResponsableStocks> responsablePage = responsableStocksRepository.findAll(pr);
        if (responsablePage.isEmpty()) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé pour la page " + (page + 1));
        }
        return responsablePage.getContent().stream().map(this::toDTO).toList();
    }

    public Long count() throws ExceptionResponsableStockNonTrouve {
        Long count = responsableStocksRepository.count();
        if (count == 0) {
            throw new ExceptionResponsableStockNonTrouve("Aucun responsable de stock trouvé");
        }
        return count;
    }
}
