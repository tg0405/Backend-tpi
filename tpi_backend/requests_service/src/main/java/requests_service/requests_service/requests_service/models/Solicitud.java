package requests_service.requests_service.requests_service.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Table(name = "solicitudes")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String numeroSolicitud;

    @Column(nullable = false)
    private UUID clienteId; 

    @Column(nullable = false)
    private UUID contenedorId;

    @Column(nullable = false)
    private String estado = "borrador"; 

    private Double costoEstimado;
    private Double costoFinal;
    private Double tiempoEstimado;
    private Double tiempoReal;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
}