package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.sql.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "produit_ventes")
public class ProduitVentes {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idProduitVentes;

    @NotNull(message = "La date de vente est obligatoire")
    @Column(nullable = false)
    private Date dateVente;

    @ManyToOne
    @JoinColumn(name = "idProduit")
    private Produits produits;

    @ManyToOne
    @JoinColumn(name = "idHistoriqueVente")
    private HistoriqueVentes historiqueVentes;
}
