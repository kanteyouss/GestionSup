package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class HistoriqueVentesDTO {
    @NotNull
    @Positive
    private Integer quantiteVendue;

    @NotNull
    private Date dateVente;

    // ID du produit à lier (obligatoire pour création)
    @NotNull
    private Long idProduit;
}
