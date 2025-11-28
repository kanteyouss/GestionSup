package com.MonprojetSup.MonprojetSup.repository;

import com.MonprojetSup.MonprojetSup.entity.Notifications;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notifications, Long> {
}
