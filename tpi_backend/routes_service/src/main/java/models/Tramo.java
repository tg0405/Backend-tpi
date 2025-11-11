package models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tramo")
@Data
public class Tramo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "ruta_id", nullable = false)
    private Ruta ruta;

    @Column(name = "origen_id", nullable = false)
    private UUID origenId; 

    @Column(name = "destino_id", nullable = false)
    private UUID destinoId; 
    
    @Column(name = "camion_id")
    private UUID camionId;

    @Column(name = "estado", nullable = false)
    private String estado;

    @Column(name = "tipo_tramo", nullable = false)
    private String tipoTramo;

    @Column(name = "costo_aproximado", columnDefinition = "NUMERIC(10, 2)")
    private Double costoAproximado;

    @Column(name = "costo_real", columnDefinition = "NUMERIC(10, 2)")
    private Double costoReal;

    @Column(name = "distancia_metros")
    private Double distanciaMetros;

    @Column(name = "duracion_segundos")
    private Double duracionSegundos;

    @Column(name = "fecha_hora_inicio_estimada")
    private LocalDateTime fechaHoraInicioEstimada;

    @Column(name = "fecha_hora_fin_estimada")
    private LocalDateTime fechaHoraFinEstimada;
    
    @Column(name = "fecha_hora_inicio_real")
    private LocalDateTime fechaHoraInicioReal;

    @Column(name = "fecha_hora_fin_real")
    private LocalDateTime fechaHoraFinReal;
}
