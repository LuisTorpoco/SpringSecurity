package es.neesis.security.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "MODIFICATION_LOGS")
public class ModificationLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String usernameEditor;   // El admin que hace el cambio
    private String usernameAfectado; // El usuario modificado
    private String campo;   // "email", "telefono", etc.
    private String valorOriginal;
    private String valorNuevo;
    private LocalDateTime fechaModificacion;

    public ModificationLogEntity(String editor, String afectado, String campo, String viejo, String nuevo) {
        this.usernameEditor = editor;
        this.usernameAfectado = afectado;
        this.campo = campo;
        this.valorOriginal = viejo;
        this.valorNuevo = nuevo;
        this.fechaModificacion = LocalDateTime.now();
    }
}