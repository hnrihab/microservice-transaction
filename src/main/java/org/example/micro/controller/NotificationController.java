package org.example.micro.controller;

import lombok.RequiredArgsConstructor;
import org.example.micro.entities.Notification;
import org.example.micro.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    // Créer une notification (simuler transaction)
    @PostMapping("/simulate")
    public Notification simulateTransaction(@RequestParam Long userId,
                                            @RequestParam String message) {
        Notification notif = new Notification();
        notif.setUserId(userId);
        notif.setMessage(message);
        return service.create(notif);
    }

    // Récupérer toutes les notifications d'un utilisateur
    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
}
