package controllers;


import lombok.Data;
import lombok.RequiredArgsConstructor;
import models.DistanciaInfo;
import models.Ruta;
import models.Tramo;
import models.Ubicacion;
import repositories.RutaRepository;
import repositories.TramoRepository;
import repositories.UbicacionRepository;
import services.GeoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rutas")
@RequiredArgsConstructor
public class RoutesController {

    private final RutaRepository rutaRepository;
    private final TramoRepository tramoRepository;
    private final UbicacionRepository ubicacionRepository;
    private final GeoService geoService; 

    @PostMapping("/{solicitudId}")
    @PreAuthorize("hasRole('OPERADOR') or hasRole('ADMINISTRADOR')")
    public ResponseEntity<Ruta> planificarRutaInicial(@PathVariable UUID solicitudId, @RequestBody RutaPlanificacionDTO planDto) {
        
        Ruta nuevaRuta = new Ruta();
        nuevaRuta.setSolicitudId(solicitudId);
        nuevaRuta.setCantidadTramos(planDto.getTramos().size());
        
        Ruta rutaGuardada = rutaRepository.save(nuevaRuta);

        double costoTotalEstimado = 0.0;
        long tiempoTotalEstimadoSegundos = 0L;

        for (RutaPlanificacionDTO.TramoDTO tramoDto : planDto.getTramos()) {
            
            Ubicacion origen = ubicacionRepository.save(tramoDto.getOrigen());
            Ubicacion destino = ubicacionRepository.save(tramoDto.getDestino());

            String origenOSRM = String.format("%s,%s", origen.getLon(), origen.getLat());
            String destinoOSRM = String.format("%s,%s", destino.getLon(), destino.getLat());
            
            DistanciaInfo info = geoService.calcularDistancia(origenOSRM, destinoOSRM);
            
            double distanciaKm = info.getDistance() / 1000.0;
            double costoEstimadoTramo = distanciaKm * 5000; 

            Tramo tramo = new Tramo();
            tramo.setRuta(rutaGuardada);
            tramo.setOrigenId(origen.getId());    
            tramo.setDestinoId(destino.getId()); 
            tramo.setTipoTramo(tramoDto.getTipoTramo());
            tramo.setEstado("Estimado");
            tramo.setDistanciaMetros(info.getDistance());
            tramo.setDuracionSegundos(info.getDuration());
            tramo.setCostoAproximado(costoEstimadoTramo);

            tramoRepository.save(tramo);

            costoTotalEstimado += costoEstimadoTramo;
            tiempoTotalEstimadoSegundos += info.getDuration();
        }
        
        rutaGuardada.setCostoEstimado(costoTotalEstimado);
        rutaGuardada.setTiempoEstimadoSegundos(tiempoTotalEstimadoSegundos);
        Ruta rutaFinal = rutaRepository.save(rutaGuardada);

        return ResponseEntity.ok(rutaFinal);
    }
    
    @PutMapping("/tramos/{id}/asignar")
    @PreAuthorize("hasRole('OPERADOR') or hasRole('ADMINISTRADOR')")
    public ResponseEntity<Tramo> asignarCamionATramo(@PathVariable UUID id, @RequestParam UUID camionId) {
        return ResponseEntity.ok().build(); 
    }

    @Data
    public static class RutaPlanificacionDTO {
        private String nombreRuta;
        private List<TramoDTO> tramos;
        
        @Data
        public static class TramoDTO {
            private Ubicacion origen;
            private Ubicacion destino; 
            private String tipoTramo;
            private LocalDateTime fechaHoraInicioEstimada;
        }
    }
}
