package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitCommandeDTO {
    private Long idProduitCommande;

    @NotNull
    @Positive
    private Integer quantite;

    @NotNull
    @Positive
    private Double prixUnitaire;

    private Long idProduit;
    private String nomProduit;

    private Long idCommande;
    private String numeroCommande;
}
