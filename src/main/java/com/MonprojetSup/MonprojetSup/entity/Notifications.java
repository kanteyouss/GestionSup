package com.MonprojetSup.MonprojetSup.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité Notifications - Système centralisé de notifications pour tous les utilisateurs
 */
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "notifications")
public class Notifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNotification;

    @NotNull(message = "Le sujet est obligatoire")
    @NotBlank(message = "Le sujet ne peut pas être vide")
    @Size(max = 200, message = "Le sujet ne peut pas dépasser 200 caractères")
    @Column(nullable = false, length = 200)
    private String sujet;

    @NotNull(message = "Le message est obligatoire")
    @NotBlank(message = "Le message ne peut pas être vide")
    @Size(max = 2000, message = "Le message ne peut pas dépasser 2000 caractères")
    @Column(nullable = false, length = 2000)
    private String message;

    @Column(nullable = false)
    private LocalDateTime dateEnvoi;

    @Column(nullable = false)
    @Builder.Default
    private Boolean lue = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean emailEnvoye = false;

    // Relation ManyToOne vers User (destinataire de la notification)
    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false, referencedColumnName = "id_user")
    private User user;
}

