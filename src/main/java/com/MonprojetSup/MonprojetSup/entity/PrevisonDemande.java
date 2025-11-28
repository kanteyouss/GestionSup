package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "previson_demande")
public class PrevisonDemande {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idPrevisonDemande;

    @NotNull(message = "Le nom du produit est obligatoire")
    @NotBlank(message = "Le nom du produit ne peut pas être vide")
    @Column(nullable = false)
    private String produit;

    @NotNull(message = "La quantité prévue est obligatoire")
    @Positive(message = "La quantité prévue doit être positive")
    @Column(nullable = false)
    private Integer quantitePrevue;
}
