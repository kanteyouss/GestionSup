package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class HistoriqueVentesDTO {
    private Long idHistoriqueVente;

    @NotNull
    @Positive
    private Integer quantiteVendue;

    @NotNull
    private Date dateVente;
}

