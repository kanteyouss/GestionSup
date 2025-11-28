package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitVentesDTO {
    private Long idProduitVentes;

    @NotNull
    private Date dateVente;

    private Long idProduit;
    private String nomProduit;

    private Long idHistoriqueVente;
}

