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

    @NotNull(message = "Le nom du responsable est obligatoire")
    @NotBlank(message = "Le nom du responsable ne peut pas être vide")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Column(nullable = false, length = 100)
    private String nomResponsable;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Column(nullable = false, unique = true)
    private String emailResponsable;

}
