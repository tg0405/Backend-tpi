package models;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "ruta")
@Data
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "solicitud_id", nullable = false)
    private UUID solicitudId;

    @Column(name = "cantidad_tramos", nullable = false)
    private Integer cantidadTramos;

    @Column(name = "costo_estimado", columnDefinition = "NUMERIC(10, 2)")
    private Double costoEstimado;

    @Column(name = "tiempo_estimado_segundos")
    private Long tiempoEstimadoSegundos;
}
