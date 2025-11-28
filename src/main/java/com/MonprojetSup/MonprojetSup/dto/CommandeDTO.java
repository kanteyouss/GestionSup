package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class CommandeDTO {
    private Long idCommande;

    @NotNull
    @NotBlank
    private String numeroCommande;

    private String statutCommande;

    private Long idFournisseur;
    private String nomFournisseur;

    private Long idResponsableAchat;
    private String nomResponsable;
}

