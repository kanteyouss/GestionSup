package com.MonprojetSup.MonprojetSup.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class CommandeDTO {
    @NotNull
    @NotBlank
    private Long idCommande;
    private Long idProduit;
    @Size(max = 2, message = "Le statut ne peut pas dépasser 50 caractères")
    @Column(length = 2)
    private String statutCommande;
    private Long idFournisseur;
    private Long idResponsableAchat;

    private int quantiteCommande;
    private double unitaireCommande;
}
