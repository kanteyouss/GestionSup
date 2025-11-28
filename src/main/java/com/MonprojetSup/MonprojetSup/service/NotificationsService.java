package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.MonprojetSup.MonprojetSup.repository.NotificationRepository;

@RequiredArgsConstructor
@Service

public class NotificationsService {
    private final NotificationRepository notificationRepository;
}
