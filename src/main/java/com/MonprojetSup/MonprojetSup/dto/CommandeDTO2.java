package com.MonprojetSup.MonprojetSup.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class CommandeDTO2 {
    private String nomProduit;
    private String nomFournisseur;
    private String emailFournisseur;
    private String nomResponsableAchat;
    private int quantiteCommande;
    private double unitaireCommande;
}
