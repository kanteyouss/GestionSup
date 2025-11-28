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
@Table(name = "produit_commandes")
public class ProduitCommandes {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idProduitCommande;

    @NotNull(message = "La quantité est obligatoire")
    @Positive(message = "La quantité doit être positive")
    @Column(nullable = false)
    private Integer quantite;

    @NotNull(message = "Le prix unitaire est obligatoire")
    @Positive(message = "Le prix unitaire doit être positif")
    @Column(nullable = false)
    private Double prixUnitaire;

    @NotNull(message = "Le produit est obligatoire")
    @ManyToOne
    @JoinColumn(name = "idProduits", nullable = false)
    private Produits produit;

    @NotNull(message = "La commande est obligatoire")
    @ManyToOne
    @JoinColumn(name = "idCommande", nullable = false)
    private Commandes commande;

}
