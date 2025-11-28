package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.CategorieDTO;
import com.MonprojetSup.MonprojetSup.dto.CategorieDTOSansDate;
import com.MonprojetSup.MonprojetSup.entity.Categories;
import com.MonprojetSup.MonprojetSup.repository.CategorieRepository;
import jakarta.validation.Valid;
import jdk.dynalink.linker.LinkerServices;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.ProduitPrevisionRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategorieService {
    private final CategorieRepository categorieRepository;
    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public CategorieDTO ajouterCategorie(CategorieDTOSansDate categorieDTOSansDate) {
        Categories categorie = new Categories();
        categorie.setNomCategorie(categorieDTOSansDate.getNomCategorie().toUpperCase());
        categorie.setDateCreation(LocalDate.now());
        CategorieDTO categorieDTO = new CategorieDTO();
        categorieDTO.setNomCategorie(categorie.getNomCategorie().toUpperCase());
        categorieDTO.setDateCreation(categorie.getDateCreation().toString());
        categorieRepository.save(categorie);
        return categorieDTO;
    }

    public List<CategorieDTO> afficherCategorie() {
        List<Categories> categories = categorieRepository.findAll();
        List<CategorieDTO> categorieDTOSList = new ArrayList<>();

        for (Categories categorie : categories) {
            CategorieDTO dto = new CategorieDTO();  // créer un NOUVEL objet

            dto.setNomCategorie(categorie.getNomCategorie().toUpperCase());
            dto.setDateCreation(categorie.getDateCreation().toString());

            categorieDTOSList.add(dto);
        }

        return categorieDTOSList;
    }


    public List<CategorieDTO> afficherCategorieParNom(String nomCategorie) {
        List<Categories> categories = categorieRepository.findByNomCategorie2(nomCategorie.toUpperCase());

        if (categories.isEmpty()) {
            throw new RuntimeException("Aucune catégorie trouvée");
        }

        return categories.stream()
                .map(c -> new CategorieDTO(
                        c.getNomCategorie().toUpperCase(),
                        c.getDateCreation().toString()
                ))
                .toList();
    }


    public String supprimerCategorieParID(Long idCategorie) {
        Optional<Categories> categoriesOptional = categorieRepository.findById(idCategorie);
        if (categoriesOptional.isPresent()) {
            categorieRepository.delete(categoriesOptional.get());
            return "Categorie supprimée avec succès";
        } else {
            throw new RuntimeException("Categorie non trouvée");
        }
    }

    public CategorieDTO modifierCategorie(Long idCategorie, @Valid CategorieDTOSansDate categorieDTOSansDate) {
        Optional<Categories> categoriesOptional = categorieRepository.findById(idCategorie);
        if (categoriesOptional.isPresent()) {
            Categories categorie = categoriesOptional.get();
            categorie.setNomCategorie(categorieDTOSansDate.getNomCategorie().toUpperCase());
            categorieRepository.save(categorie);

            CategorieDTO categorieDTO = new CategorieDTO();
            categorieDTO.setNomCategorie(categorie.getNomCategorie().toUpperCase());
            categorieDTO.setDateCreation(categorie.getDateCreation().toString());

            return categorieDTO;
        } else {
            throw new RuntimeException("Categorie non trouvée");
        }
    }


    public Page<CategorieDTO> afficherCategorieParPage(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Categories> categoriePage = categorieRepository.findAll(pageRequest);
        return categoriePage.map(c -> new CategorieDTO(
                c.getNomCategorie().toUpperCase(),
                c.getDateCreation().toString()
        ));


}

    public Long countCategories() {
        return categorieRepository.countCategories();
    }

    public List<CategorieDTO> trierCategorieRecent() {
        List<Categories> categories = new ArrayList<>();
        categories=categorieRepository.trierCategorieRecent();
        return categories.stream()
                .map(c -> new CategorieDTO(c.getNomCategorie(),c.getDateCreation().toString()))
                .toList();

    }
}
