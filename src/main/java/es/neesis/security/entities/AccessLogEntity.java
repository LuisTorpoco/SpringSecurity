package es.neesis.security.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "ACCESS_LOGS")
public class AccessLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private LocalDateTime fechaAcceso;

    public AccessLogEntity(String username, String email, LocalDateTime fechaAcceso) {
        this.username = username;
        this.email = email;
        this.fechaAcceso = fechaAcceso;
    }
}