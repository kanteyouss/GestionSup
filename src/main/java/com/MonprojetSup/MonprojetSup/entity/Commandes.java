package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "commandes")
public class Commandes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idCommande;
    private LocalDate dateCommande;

    @Size(max = 2, message = "Le statut ne peut pas dépasser 50 caractères")
    @Column(length = 2)
    private String statutCommande;

    private int quantiteCommande;
    private double unitaireCommande;

    @ManyToOne
    @JoinColumn(name = "idFournisseur")
    private Fournisseurs fournisseurs;
    @ManyToOne
    @JoinColumn(name = "idProduit")
    private Produits produit;

    @ManyToOne
    @JoinColumn(name = "idResponsable")
    private ResponsableStocks responsableStocks;

}
