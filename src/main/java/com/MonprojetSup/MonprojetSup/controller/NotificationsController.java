package com.MonprojetSup.MonprojetSup.controller;

import com.MonprojetSup.MonprojetSup.dto.NotificationDTO2;
import com.MonprojetSup.MonprojetSup.exception.exceptionPerso.ExceptionNotificationNonTrouvee;
import com.MonprojetSup.MonprojetSup.service.NotificationsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class NotificationsController {
    private final NotificationsService notificationsService;

    @PostMapping("/ajouterNotification")
    public NotificationDTO2 ajouterNotification(@Valid @RequestBody NotificationDTO2 dto) {
        return notificationsService.ajouterNotification(dto);
    }

    @GetMapping("/obtenirToutesLesNotifications")
    public List<NotificationDTO2> obtenirToutesLesNotifications() throws ExceptionNotificationNonTrouvee {
        return notificationsService.obtenirToutesLesNotifications();
    }

    @GetMapping("/obtenirNotificationParId/{id}")
    public NotificationDTO2 obtenirNotificationParId(@PathVariable Long id) throws ExceptionNotificationNonTrouvee {
        return notificationsService.obtenirNotificationParId(id);
    }

    @PutMapping("/modifierNotification/{id}")
    public NotificationDTO2 modifierNotification(@PathVariable Long id, @Valid @RequestBody NotificationDTO2 dto) throws ExceptionNotificationNonTrouvee {
        return notificationsService.modifierNotification(id, dto);
    }

    @DeleteMapping("/supprimerNotification/{id}")
    public String supprimerNotification(@PathVariable Long id) throws ExceptionNotificationNonTrouvee {
        return notificationsService.supprimerNotification(id);
    }

    @GetMapping("/obtenirNotificationsParPage")
    public Page<NotificationDTO2> obtenirNotificationsParPage(@RequestParam int page, @RequestParam int size) throws ExceptionNotificationNonTrouvee {
        return notificationsService.obtenirNotificationsParPage(page, size);
    }

    @GetMapping("/compterNotifications")
    public Long compterNotifications() throws ExceptionNotificationNonTrouvee {
        return notificationsService.compterNotifications();
    }
}
