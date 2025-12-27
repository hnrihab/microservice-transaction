package org.example.micro.service;

import lombok.RequiredArgsConstructor;
import org.example.micro.entities.Notification;
import org.example.micro.repositories.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repository;

    public Notification create(Notification notification) {
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRead(false);
        return repository.save(notification);
    }

    public List<Notification> getByUser(Long userId) {
        return repository.findByUserId(userId);
    }
}
