package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.sql.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "historique_ventes")
public class HistoriqueVentes {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idHistoriqueVente;

    @NotNull(message = "La quantité vendue est obligatoire")
    @Positive(message = "La quantité vendue doit être positive")
    @Column(nullable = false)
    private Integer quantiteVendue;

    @NotNull(message = "La date de vente est obligatoire")
    @Column(nullable = false)
    private Date dateVente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idProduit")
    private Produits produit;
}
