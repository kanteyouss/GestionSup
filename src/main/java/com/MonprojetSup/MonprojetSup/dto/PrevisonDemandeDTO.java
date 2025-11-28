package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class PrevisonDemandeDTO {
    private Long idPrevisonDemande;

    @NotNull
    @NotBlank
    private String produit;

    @NotNull
    @Positive
    private Integer quantitePrevue;
}

