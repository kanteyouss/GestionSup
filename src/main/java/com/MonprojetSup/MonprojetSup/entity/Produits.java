package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "produits")
public class Produits{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idProduit;

    @NotNull(message = "Le nom du produit est obligatoire")
    @NotBlank(message = "Le nom du produit ne peut pas être vide")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Column(nullable = false, length = 100)
    private String nomProduit;

    @Size(max = 500, message = "La description ne peut pas dépasser 500 caractères")
    @Column(length = 500)
    private String descriptionProduit;

    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être positif")
    @Column(nullable = false)
    private Double prixProduit;

    @NotNull(message = "La quantité en stock est obligatoire")
    @Min(value = 0, message = "La quantité ne peut pas être négative")
    @Column(nullable = false)
    private Integer quantiteEnStock;

    @NotNull(message = "Le seuil de réapprovisionnement est obligatoire")
    @Min(value = 0, message = "Le seuil ne peut pas être négatif")
    @Column(nullable = false)
    private Integer seuilReapprovisionnement;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idCategorie")
    private Categories categorie;

//    @ManyToOne
//    @JoinColumn(name = "idProduitVentes")
//    private ProduitVentes produitVentes;

}
