package models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contenedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Container {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String identificacionUnica;

    @Column(nullable = false)
    private Double peso;

    @Column(nullable = false)
    private Double volumen;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoContenedor estado;

    @Column(nullable = false)
    private Long clienteId;
}