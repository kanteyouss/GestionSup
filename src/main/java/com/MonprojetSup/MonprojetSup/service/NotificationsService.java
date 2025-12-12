package com.MonprojetSup.MonprojetSup.service;

import com.MonprojetSup.MonprojetSup.dto.NotificationDTO2;
import com.MonprojetSup.MonprojetSup.entity.Fournisseurs;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionNotificationNonTrouvee;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.NotificationRepository;
import com.MonprojetSup.MonprojetSup.entity.Notifications;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class NotificationsService {
    private final NotificationRepository notificationRepository;

    private NotificationDTO2 convertirEnDTOsansId(Notifications notification) {
        if (notification == null) return null;
        return new NotificationDTO2(
                notification.getMessage(),
                null, // typeNotification
                notification.getFournisseurs() != null ? notification.getFournisseurs().getIdFournisseur() : null
        );
    }

    private Notifications convertirEnEntite(NotificationDTO2 dto) {
        if (dto == null) return null;
        Notifications notification = new Notifications();
        notification.setMessage(dto.getMessageNotification());
        notification.setDateNotification(LocalDateTime.now());
        notification.setLue(false);
        if (dto.getIdFournisseurs() != null) {
            Fournisseurs fournisseurs = new Fournisseurs();
            fournisseurs.setIdFournisseur(dto.getIdFournisseurs());
            notification.setFournisseurs(fournisseurs);
        }
        return notification;
    }

    public NotificationDTO2 ajouterNotification(NotificationDTO2 dto) {
        Notifications notification = convertirEnEntite(dto);
        Notifications notificationSauvegardee = notificationRepository.save(notification);
        return convertirEnDTOsansId(notificationSauvegardee);
    }

    public List<NotificationDTO2> obtenirToutesLesNotifications() throws ExceptionNotificationNonTrouvee {
        List<Notifications> notifications = notificationRepository.findAll();
        if (notifications.isEmpty()) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification trouvée");
        }
        return notifications.stream().map(this::convertirEnDTOsansId).toList();
    }

    public NotificationDTO2 obtenirNotificationParId(Long id) throws ExceptionNotificationNonTrouvee {
        Optional<Notifications> notificationOptional = notificationRepository.findById(id);
        if (notificationOptional.isEmpty()) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification correspondant à l'ID " + id);
        }
        return convertirEnDTOsansId(notificationOptional.get());
    }

    public NotificationDTO2 modifierNotification(Long id, NotificationDTO2 dto) throws ExceptionNotificationNonTrouvee {
        Optional<Notifications> notificationOptional = notificationRepository.findById(id);
        if (notificationOptional.isEmpty()) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification correspondant à l'ID " + id);
        }
        
        Notifications notification = notificationOptional.get();
        notification.setMessage(dto.getMessageNotification());
        if (dto.getIdFournisseurs() != null) {
            Fournisseurs fournisseurs = new Fournisseurs();
            fournisseurs.setIdFournisseur(dto.getIdFournisseurs());
            notification.setFournisseurs(fournisseurs);
        }
        Notifications notificationSauvegardee = notificationRepository.save(notification);
        return convertirEnDTOsansId(notificationSauvegardee);
    }

    public String supprimerNotification(Long id) throws ExceptionNotificationNonTrouvee {
        Optional<Notifications> notificationOptional = notificationRepository.findById(id);
        if (notificationOptional.isEmpty()) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification correspondant à l'ID " + id);
        }
        notificationRepository.delete(notificationOptional.get());
        return "Notification supprimée avec succès";
    }

    public Page<NotificationDTO2> obtenirNotificationsParPage(int page, int size) throws ExceptionNotificationNonTrouvee {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Notifications> notificationPage = notificationRepository.findAll(pageRequest);
        if (notificationPage.isEmpty()) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification trouvée pour la page " + (page + 1));
        }
        return notificationPage.map(this::convertirEnDTOsansId);
    }

    public Long compterNotifications() throws ExceptionNotificationNonTrouvee {
        Long count = notificationRepository.count();
        if (count == 0) {
            throw new ExceptionNotificationNonTrouvee("Aucune notification trouvée");
        }
        return count;
    }
}
