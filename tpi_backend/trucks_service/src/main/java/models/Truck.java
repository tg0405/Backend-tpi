package models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trucks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Truck {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String dominio;

    @Column(nullable = false)
    private String nombreTransportista;

    @Column(nullable = false)
    private String telefono;

    @Column(nullable = false)
    private Double capacidadPeso;

    @Column(nullable = false)
    private Double capacidadVolumen;

    @Column(nullable = false)
    private Boolean disponible;

    @Column(nullable = false)
    private Double costoBasePorKm;

    @Column(nullable = false)
    private Double consumoPorKm;
}
