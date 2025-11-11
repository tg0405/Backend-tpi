package services;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import models.EstadoTramo;
import models.Tramo;
import repositories.TramoRepository; 

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TramoRepository tramoRepository;

    public Tramo iniciarTramo(Long id) {
        Tramo tramo = tramoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado"));

        tramo.setEstado(EstadoTramo.INICIADO);
        tramo.setFechaHoraInicio(LocalDateTime.now());

        return tramoRepository.save(tramo);
    }

    public Tramo finalizarTramo(Long id, Double costoReal) {
        Tramo tramo = tramoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado"));

        tramo.setEstado(EstadoTramo.FINALIZADO);
        tramo.setFechaHoraFin(LocalDateTime.now());
        tramo.setCostoReal(costoReal);

        return tramoRepository.save(tramo);
    }

    public List<Tramo> obtenerTramosPorRuta(Long rutaId) {
        return tramoRepository.findByRutaId(rutaId);
    }

    public Tramo obtenerPorId(Long id) {
        return tramoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado"));
    }
}
