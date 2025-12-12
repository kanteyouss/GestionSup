package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO.ProduitPrevisionDTO2;
import com.MonprojetSup.MonprojetSup.repository.ProduitPrevisionRepository;
import com.MonprojetSup.MonprojetSup.entity.ProduitPrevision;
import com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO.ProduitPrevisionDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitPrevisionService {
    private final ProduitPrevisionRepository produitPrevisionRepository;

    private ProduitPrevisionDTO toDTO(ProduitPrevision p) {
        if (p == null) return null;
        return new ProduitPrevisionDTO(
                p.getIdProduitPrevision(),
                p.getProduit() != null ? p.getProduit().getIdProduit() : null,
                p.getPrevisionDemande() != null ? p.getPrevisionDemande().getIdPrevisonDemande() : null
        );
    }

    private ProduitPrevisionDTO2 toDTORetour(ProduitPrevision p) {
        if (p == null) return null;
        return new ProduitPrevisionDTO2(
                p.getProduit().getNomProduit(),
                p.getPrevisionDemande().getQuantitePrevue(),
                p.getProduit().getDescriptionProduit(),
                p.getPrevisionDemande().getDatePrevision().toString()
        );
    }

    private ProduitPrevision toEntity(ProduitPrevisionDTO dto) {
        ProduitPrevision p = new ProduitPrevision();
        p.setIdProduitPrevision(dto.getIdProduitPrevision());
        if (dto.getIdProduit() != null) {
            com.MonprojetSup.MonprojetSup.entity.Produits prod = new com.MonprojetSup.MonprojetSup.entity.Produits();
            prod.setIdProduit(dto.getIdProduit());
            p.setProduit(prod);
        }
        if (dto.getIdPrevisonDemande() != null) {
            com.MonprojetSup.MonprojetSup.entity.PrevisonDemande prev = new com.MonprojetSup.MonprojetSup.entity.PrevisonDemande();
            prev.setIdPrevisonDemande(dto.getIdPrevisonDemande());
            p.setPrevisionDemande(prev);
        }
        return p;
    }

    public ProduitPrevisionDTO2 create(ProduitPrevisionDTO dto) {
        ProduitPrevision p = toEntity(dto);
        ProduitPrevision saved = produitPrevisionRepository.save(p);
        return toDTORetour(saved);
    }

    public List<ProduitPrevisionDTO2> findAll() {
        return produitPrevisionRepository.findAll().stream().map(this::toDTORetour).toList();
    }

    public ProduitPrevisionDTO2 findById(Long id) {
        ProduitPrevision p = produitPrevisionRepository.findById(id).orElseThrow(() -> new RuntimeException("ProduitPrevision non trouvé"));
        return toDTORetour(p);
    }

    public ProduitPrevisionDTO2 update(Long id, ProduitPrevisionDTO dto) {
        ProduitPrevision p = produitPrevisionRepository.findById(id).orElseThrow(() -> new RuntimeException("ProduitPrevision non trouvé"));
        if (dto.getIdProduit() != null) {
            com.MonprojetSup.MonprojetSup.entity.Produits prod = new com.MonprojetSup.MonprojetSup.entity.Produits();
            prod.setIdProduit(dto.getIdProduit());
            p.setProduit(prod);
        }
        if (dto.getIdPrevisonDemande() != null) {
            com.MonprojetSup.MonprojetSup.entity.PrevisonDemande prev = new com.MonprojetSup.MonprojetSup.entity.PrevisonDemande();
            prev.setIdPrevisonDemande(dto.getIdPrevisonDemande());
            p.setPrevisionDemande(prev);
        }
        ProduitPrevision saved = produitPrevisionRepository.save(p);
        return toDTORetour(saved);
    }

    public ProduitPrevisionDTO2 delete(Long id) {
        ProduitPrevision p = produitPrevisionRepository.findById(id).orElseThrow(() -> new RuntimeException("ProduitPrevision non trouvé"));
        produitPrevisionRepository.delete(p);
        return toDTORetour(p);
    }

    public Page<ProduitPrevisionDTO2> findPage(int page, int size) {
        PageRequest pr = PageRequest.of(page, size);
        return produitPrevisionRepository.findAll(pr).map(this::toDTORetour);
    }
}
