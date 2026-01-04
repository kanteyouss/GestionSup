package com.MonprojetSup.MonprojetSup.repository;

import com.MonprojetSup.MonprojetSup.entity.Notifications;
import com.MonprojetSup.MonprojetSup.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notifications, Long> {

    // Trouver toutes les notifications d'un utilisateur
    List<Notifications> findByUser(User user);

    // Trouver les notifications non lues d'un utilisateur
    List<Notifications> findByUserAndLueFalse(User user);

    // Trouver les notifications lues d'un utilisateur
    List<Notifications> findByUserAndLueTrue(User user);

    // Compter les notifications non lues d'un utilisateur
    Long countByUserAndLueFalse(User user);
}

