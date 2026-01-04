package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.entity.User;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionUserNonTrouve;
import com.MonprojetSup.MonprojetSup.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;


/**
 * Service centralisé pour la gestion des notifications
 * Permet d'envoyer des notifications à tous les types d'utilisateurs
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationsService {

    private final UserRepository userRepository;
    private final JavaMailSender mailSender;

    /**
     * Envoyer un email simple à un utilisateur
     */
    public void envoyerEmailSimple(Long userId, String sujet, String message) throws ExceptionUserNonTrouve {
        log.info("📧 Envoi d'email pour l'utilisateur ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ExceptionUserNonTrouve("Utilisateur non trouvé avec l'ID: " + userId));

        envoyerEmail(user.getEmail(), sujet, message, user.getPrenom(), user.getNom());
    }

    /**
     * Envoyer un email (méthode privée asynchrone)
     */
    @Async
    private void envoyerEmail(String destinataire, String sujet, String message, String prenom, String nom) {
        try {
            log.info("📧 Envoi d'email à: {}", destinataire);

            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom("kanteyoussoufaziz5@gmail.com");
            mailMessage.setTo(destinataire);
            mailMessage.setSubject(sujet);
            mailMessage.setText(String.format(
                    "Bonjour %s %s,\n\n%s\n\n" +
                            "Cordialement,\nL'équipe MonprojetSup",
                    prenom,
                    nom,
                    message
            ));

            mailSender.send(mailMessage);
            log.info("✅ Email envoyé avec succès à: {}", destinataire);

        } catch (Exception e) {
            log.error("❌ Erreur lors de l'envoi de l'email à {}: {}", destinataire, e.getMessage());
        }
    }


}
