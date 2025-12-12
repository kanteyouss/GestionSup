package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.dao.DataAccessException;

import java.sql.Date;
import java.time.LocalDate;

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

   @NotNull(message = "La date prévue est obligatoire")
   @Column(nullable = false)
    private LocalDate datePrevision;

    @NotNull(message = "La quantité prévue est obligatoire")
    @Positive(message = "La quantité prévue doit être positive")
    @Column(nullable = false)
    private Integer quantitePrevue;
}
