package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.sql.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "fournisseurs")
public class Fournisseurs {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idFournisseur;

    @NotNull(message = "Le nom du fournisseur est obligatoire")
    @NotBlank(message = "Le nom du fournisseur ne peut pas être vide")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Column(nullable = false, length = 100)
    private String nomFournisseur;

    @NotBlank(message = "Le contact est obligatoire")
    @Column(nullable = false)
    private String contactFournisseur;

    @Size(max = 200, message = "L'adresse ne peut pas dépasser 200 caractères")
    @Column(length = 200)
    private String adresseFournisseur;

    private Date dateLivraison;

    @Size(max = 50, message = "Le statut ne peut pas dépasser 50 caractères")
    @Column(length = 50)
    private String statutFournisseur;

    @Email(message = "L'email doit être valide")
    @Column(unique = true)
    private String emailFournisseur;
}