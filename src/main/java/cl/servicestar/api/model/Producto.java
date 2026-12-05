package cl.servicestar.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

// Equipo del catálogo de la tienda (tabla producto).
@Data
@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, length = 80)
    private String categoria;

    @Column(nullable = false, length = 80)
    private String marca;

    // Opcional: texto destacado que se muestra en la tarjeta.
    @Column(length = 60)
    private String etiqueta;

    @Column(nullable = false, length = 500)
    private String imagen;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void asignarFechaCreacion() {
        this.fechaCreacion = LocalDateTime.now();
    }
}
