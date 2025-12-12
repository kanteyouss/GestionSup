package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.Produits.ProduitDTOParametre;
import com.MonprojetSup.MonprojetSup.repository.CategorieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ProduitsRepository;
import com.MonprojetSup.MonprojetSup.entity.Produits;
import com.MonprojetSup.MonprojetSup.entity.Categories;
import com.MonprojetSup.MonprojetSup.dto.Produits.ProduitDTO;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitSevice {
    private final ProduitsRepository produitRepository;
    private final CategorieRepository categorieRepository;

    // Helpers de mapping
    private ProduitDTO toDTO(Produits p) {
        if (p == null) return null;
        return new ProduitDTO(

                p.getNomProduit(),
                p.getDescriptionProduit(),
                p.getPrixProduit(),
                p.getQuantiteEnStock(),
                p.getSeuilReapprovisionnement(),
                p.getCategorie() != null ? p.getCategorie().getIdCategorie() : null
        );
    }
    private ProduitDTOParametre toDTOParametre(Produits p) {
        if (p == null) return null;
        return new ProduitDTOParametre(

                p.getNomProduit(),
                p.getDescriptionProduit(),
                p.getPrixProduit(),
                p.getQuantiteEnStock(),
                p.getSeuilReapprovisionnement(),
                p.getCategorie() != null ? p.getCategorie().getNomCategorie() : null,
                p.getCategorie() != null ? p.getCategorie().getDateCreation().toString(): null
        );
    }

    private Produits toEntity(ProduitDTO dto) {
        Produits p = new Produits();

        p.setNomProduit(dto.getNomProduit());
        p.setDescriptionProduit(dto.getDescriptionProduit());
        p.setPrixProduit(dto.getPrixProduit());
        p.setQuantiteEnStock(dto.getQuantiteEnStock());
        p.setSeuilReapprovisionnement(dto.getSeuilReapprovisionnement());
        if (dto.getIdCategorie() != null) {
            Optional<Categories> categorieOpt = categorieRepository.findById(dto.getIdCategorie());
            if (categorieOpt.isPresent()) {
                p.setCategorie(categorieOpt.get());
            } else {
                throw new RuntimeException("Catégorie non trouvée avec l'id: " + dto.getIdCategorie());
            }
        }
        return p;
    }


    public List<ProduitDTOParametre> findAll() {
        return produitRepository.findAll().stream().map(this::toDTOParametre).toList();
    }

    public ProduitDTOParametre findById(Long id) {
        Produits p = produitRepository.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        return toDTOParametre(p);
    }

    public ProduitDTOParametre create(ProduitDTO produitDTO) {
        Produits p = toEntity(produitDTO);
        Produits saved = produitRepository.save(p);
        return toDTOParametre(saved);
    }

    public ProduitDTOParametre update(Long id, ProduitDTO dto) {
        Produits p = produitRepository.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        p.setNomProduit(dto.getNomProduit());
        p.setDescriptionProduit(dto.getDescriptionProduit());
        p.setPrixProduit(dto.getPrixProduit());
        p.setQuantiteEnStock(dto.getQuantiteEnStock());
        p.setSeuilReapprovisionnement(dto.getSeuilReapprovisionnement());
        if (dto.getIdCategorie() != null) {
            Optional<Categories> categorieOpt = categorieRepository.findById(dto.getIdCategorie());
            if (categorieOpt.isPresent()) {
                p.setCategorie(categorieOpt.get());
            } else {
                throw new RuntimeException("Catégorie non trouvée avec l'id: " + dto.getIdCategorie());
            }
        } else {
            p.setCategorie(null);
        }
        Produits saved = produitRepository.save(p);
        return toDTOParametre(saved);
    }

    public ProduitDTOParametre delete(Long id) {
        Produits p = produitRepository.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        produitRepository.delete(p);
        return toDTOParametre(p);
    }

    public List<ProduitDTOParametre> findPage(int page, int size) {
        PageRequest pr = PageRequest.of(page, size);
        return produitRepository.findAll(pr).getContent().stream().map(this::toDTOParametre).toList();
    }

    public Long countProducts() {
        return produitRepository.count();
    }
}
