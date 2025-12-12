package com.MonprojetSup.MonprojetSup.dto;

import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class HistoriqueVentesDTO2 {
    private Integer quantiteVendue;
    private Date dateVente;

    // Informations complètes du produit (OUTPUT) - PAS d'idProduit
    private String nomProduit;
    private String descriptionProduit;
    private Double prixProduit;
    private Integer quantiteEnStock;
    private Integer seuilReapprovisionnement;
    private String nomCategorie;
    private String dateCreation;
}
