package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitDTO {
    private Long idProduit;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    private String nomProduit;

    @Size(min = 10,max = 500)
    private String descriptionProduit;

    @NotNull
    @Positive
    private Double prixProduit;

    @NotNull
    private Integer quantiteEnStock;

    @NotNull
    private Integer seuilReapprovisionnement;

    private Long idCategorie;
    private String nomCategorie;
}

