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
@Table(name = "responsable_stocks")
public class ResponsableStocks {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idResponsable;

    @OneToOne
    @JoinColumn(name = "id_user", nullable = false, referencedColumnName = "id_user")
    private User user;

    // Autres informations spécifiques au responsable de stock peuvent être ajoutées ici
    // Ex: departement, zone, etc.

}
