package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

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

    @NotNull(message = "Le numéro de commande est obligatoire")
    @NotBlank(message = "Le numéro de commande ne peut pas être vide")
    @Column(nullable = false, unique = true)
    private String numeroCommande;

    @Size(max = 50, message = "Le statut ne peut pas dépasser 50 caractères")
    @Column(length = 50)
    private String statutCommande;

    @ManyToOne
    @JoinColumn(name = "idFournisseur")
    private Fournisseurs fournisseurs;

    @ManyToOne
    @JoinColumn(name = "idResponsableAchat")
    private ResponsableStocks responsableStocks;

}
