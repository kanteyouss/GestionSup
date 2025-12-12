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
@Table(name = "produit_prevision")
public class ProduitPrevision {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idProduitPrevision;

    @NotNull(message = "Le produit est obligatoire")
    @ManyToOne
    @JoinColumn(name = "idProduits", nullable = false)
    private Produits produit;

    @NotNull(message = "La prévision de demande est obligatoire")
    @ManyToOne
    @JoinColumn(name = "idPrevisonDemande", nullable = false)
    private PrevisonDemande previsionDemande;


}
