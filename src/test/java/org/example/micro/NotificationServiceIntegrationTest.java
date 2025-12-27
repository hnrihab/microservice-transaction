package org.example.micro;

// NotificationServiceIntegrationTest.java

import org.example.micro.entities.Notification;
import org.example.micro.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class NotificationServiceIntegrationTest {

    @Autowired
    private NotificationService service;

    @Test
    void testCreateAndFetchNotification() {
        Notification notif = new Notification();
        notif.setUserId(1L);
        notif.setMessage("Nouvelle transaction");

        Notification saved = service.create(notif);

        assertNotNull(saved.getId());
        assertEquals("Nouvelle transaction", saved.getMessage());

        List<Notification> list = service.getByUser(1L);
        assertFalse(list.isEmpty());
        assertEquals("Nouvelle transaction", list.get(0).getMessage());
    }
}
