package com.MonprojetSup.MonprojetSup.dto.ProduitPrevisionDTO;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProduitPrevisionDTO2 {

    private String nomProduit;
    private Integer quantitePrevue;
    private String description;
    private String datePrevision;


}
