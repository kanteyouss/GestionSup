package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class FournisseurDTO {
    private Long idFournisseur;

    // Informations User (si lié à un compte)
    private String nom;
    private String prenom;
    private String email;
    private String username;

    // Informations Fournisseur
    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    private String nomFournisseur;

    @NotBlank
    private String contactFournisseur;

    @Size(max = 200)
    private String adresseFournisseur;

    private Date dateLivraison;

    private String statutFournisseur;
}

