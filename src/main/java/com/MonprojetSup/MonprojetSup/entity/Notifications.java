package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "notifications")
public class Notifications {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long idNotification;

    @NotNull(message = "Le message est obligatoire")
    @NotBlank(message = "Le message ne peut pas être vide")
    @Size(max = 500, message = "Le message ne peut pas dépasser 500 caractères")
    @Column(nullable = false, length = 500)
    private String message;

    @Column(nullable = false)
    private LocalDateTime dateNotification;

    @Column(nullable = false)
    private Boolean lue = false;

    @ManyToOne
    @JoinColumn(name = "idFournisseur")
    private Fournisseurs fournisseurs;

}
