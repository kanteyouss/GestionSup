package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.HistoriqueVentesDTO;
import com.MonprojetSup.MonprojetSup.dto.HistoriqueVentesDTO2;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionHistoriqueVenteNonTrouve;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionProduitNonTrouve;
import com.MonprojetSup.MonprojetSup.repository.HistoriqueVentesRepository;
import com.MonprojetSup.MonprojetSup.repository.ProduitsRepository;
import com.MonprojetSup.MonprojetSup.entity.HistoriqueVentes;
import com.MonprojetSup.MonprojetSup.entity.Produits;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HistoriqueVentesService {
    private final HistoriqueVentesRepository historiqueVentesRepository;
    private final ProduitsRepository produitsRepository;

    private HistoriqueVentesDTO2 convertirEnDTO2(HistoriqueVentes historiqueVente) {
        if (historiqueVente == null) return null;

        HistoriqueVentesDTO2.HistoriqueVentesDTO2Builder builder = HistoriqueVentesDTO2.builder()
                .quantiteVendue(historiqueVente.getQuantiteVendue())
                .dateVente(historiqueVente.getDateVente());

        // Mapper les informations du produit si présent (sans l'idProduit)
        Produits produit = historiqueVente.getProduit();
        if (produit != null) {
            builder.nomProduit(produit.getNomProduit())
                    .descriptionProduit(produit.getDescriptionProduit())
                    .prixProduit(produit.getPrixProduit())
                    .quantiteEnStock(produit.getQuantiteEnStock())
                    .seuilReapprovisionnement(produit.getSeuilReapprovisionnement())
                    .dateCreation(produit.getCategorie().getDateCreation() != null ? produit.getCategorie().getDateCreation().toString() : null);

            // Mapper le nom de la catégorie si présente
            if (produit.getCategorie() != null) {
                builder.nomCategorie(produit.getCategorie().getNomCategorie());
            }
        }

        return builder.build();
    }

    private HistoriqueVentes convertirEnEntite(HistoriqueVentesDTO dto) throws ExceptionProduitNonTrouve {
        HistoriqueVentes historiqueVente = new HistoriqueVentes();
        historiqueVente.setQuantiteVendue(dto.getQuantiteVendue());
        historiqueVente.setDateVente(dto.getDateVente());

        // Récupérer le produit (et sa catégorie) via idProduit
        Optional<Produits> produitOptional = produitsRepository.findById(dto.getIdProduit());
        if (produitOptional.isEmpty()) {
            throw new ExceptionProduitNonTrouve("Produit non trouvé avec l'ID : " + dto.getIdProduit());
        }
        historiqueVente.setProduit(produitOptional.get());

        return historiqueVente;
    }

    public HistoriqueVentesDTO2 ajouterHistoriqueVente(HistoriqueVentesDTO dto) throws ExceptionProduitNonTrouve {
        HistoriqueVentes historiqueVente = convertirEnEntite(dto);
        HistoriqueVentes historiqueVenteSauvegarde = historiqueVentesRepository.save(historiqueVente);
        return convertirEnDTO2(historiqueVenteSauvegarde);
    }

    public List<HistoriqueVentesDTO2> obtenirTousLesHistoriquesVentes() throws ExceptionHistoriqueVenteNonTrouve {
        List<HistoriqueVentes> historiques = historiqueVentesRepository.findAll();
        if (historiques.isEmpty()) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente trouvé");
        }
        return historiques.stream().map(this::convertirEnDTO2).toList();
    }

    public HistoriqueVentesDTO2 obtenirHistoriqueVenteParId(Long id) throws ExceptionHistoriqueVenteNonTrouve {
        Optional<HistoriqueVentes> historiqueOptional = historiqueVentesRepository.findById(id);
        if (historiqueOptional.isEmpty()) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente correspondant à l'ID " + id);
        }
        return convertirEnDTO2(historiqueOptional.get());
    }

    public HistoriqueVentesDTO2 modifierHistoriqueVente(Long id, HistoriqueVentesDTO dto) throws ExceptionHistoriqueVenteNonTrouve, ExceptionProduitNonTrouve {
        Optional<HistoriqueVentes> historiqueOptional = historiqueVentesRepository.findById(id);
        if (historiqueOptional.isEmpty()) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente correspondant à l'ID " + id);
        }

        HistoriqueVentes historiqueVente = historiqueOptional.get();
        historiqueVente.setQuantiteVendue(dto.getQuantiteVendue());
        historiqueVente.setDateVente(dto.getDateVente());

        // Récupérer le produit (et sa catégorie) via idProduit
        Optional<Produits> produitOptional = produitsRepository.findById(dto.getIdProduit());
        if (produitOptional.isEmpty()) {
            throw new ExceptionProduitNonTrouve("Produit non trouvé avec l'ID : " + dto.getIdProduit());
        }
        historiqueVente.setProduit(produitOptional.get());

        HistoriqueVentes historiqueVenteSauvegarde = historiqueVentesRepository.save(historiqueVente);
        return convertirEnDTO2(historiqueVenteSauvegarde);
    }

    public String supprimerHistoriqueVente(Long id) throws ExceptionHistoriqueVenteNonTrouve {
        Optional<HistoriqueVentes> historiqueOptional = historiqueVentesRepository.findById(id);
        if (historiqueOptional.isEmpty()) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente correspondant à l'ID " + id);
        }
        historiqueVentesRepository.delete(historiqueOptional.get());
        return "Historique de vente supprimé avec succès";
    }

    public Page<HistoriqueVentesDTO2> obtenirHistoriquesVentesParPage(int page, int size) throws ExceptionHistoriqueVenteNonTrouve {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<HistoriqueVentes> historiquePage = historiqueVentesRepository.findAll(pageRequest);
        if (historiquePage.isEmpty()) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente trouvé pour la page " + (page + 1));
        }
        return historiquePage.map(this::convertirEnDTO2);
    }

    public Long compterHistoriquesVentes() throws ExceptionHistoriqueVenteNonTrouve {
        Long count = historiqueVentesRepository.count();
        if (count == 0) {
            throw new ExceptionHistoriqueVenteNonTrouve("Aucun historique de vente trouvé");
        }
        return count;
    }
}
