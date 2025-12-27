package org.example.micro.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data  // Lombok génère automatiquement getters/setters, toString, equals...

public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;       // ex: "Daily", "UserActivity"
    private LocalDateTime createdAt;
    private String content;    // JSON ou base64 du fichier PDF/Excel
}
