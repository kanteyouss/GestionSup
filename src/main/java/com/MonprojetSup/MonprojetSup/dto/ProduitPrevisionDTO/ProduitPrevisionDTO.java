package com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitPrevisionDTO {
    private Long idProduitPrevision;

    private Long idProduit;
    private Long idPrevisonDemande;
}

