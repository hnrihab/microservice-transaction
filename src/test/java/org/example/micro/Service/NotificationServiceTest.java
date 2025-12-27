package org.example.micro.Service;

import org.example.micro.entities.Notification;
import org.example.micro.repositories.NotificationRepository;
import org.example.micro.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import static org.mockito.Mockito.*; // pour when(), verify(), any(), times()
import static org.junit.jupiter.api.Assertions.*; // pour assertEquals, assertNotNull, etc.

@SpringBootTest
class NotificationServiceTest {

    @Mock
    private NotificationRepository repository;

    @InjectMocks
    private NotificationService service;

    @Test
    void shouldCreateNotificationWhenTransactionHappens() {
        // Simuler la transaction
        Long userId = 1L;
        Notification notif = new Notification();
        notif.setUserId(userId);
        notif.setMessage("Transaction effectuée");

        // Simuler le comportement du repository
        when(repository.save(any(Notification.class))).thenReturn(notif);

        // Appeler le service
        Notification result = service.create(notif);

        // Vérifier que le repository a été appelé
        verify(repository, times(1)).save(any(Notification.class));

        // Vérifier le contenu
        assertEquals("Transaction effectuée", result.getMessage());
        assertFalse(result.isRead());
        assertNotNull(result.getCreatedAt());
    }
}
