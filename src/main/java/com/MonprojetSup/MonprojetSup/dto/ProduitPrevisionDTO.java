package com.MonprojetSup.MonprojetSup.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitPrevisionDTO {
    private Long idProduitPrevision;

    private Long idProduit;
    private String nomProduit;

    private Long idPrevisonDemande;
    private Integer quantitePrevue;
}

