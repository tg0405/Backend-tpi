package controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import models.Tramo;
import services.TrackingService;

@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    @PutMapping("/tramos/{id}/iniciar")
    public ResponseEntity<Tramo> iniciarTramo(@PathVariable Long id) {
        return ResponseEntity.ok(trackingService.iniciarTramo(id));
    }

    @PutMapping("/tramos/{id}/finalizar")
    public ResponseEntity<Tramo> finalizarTramo(@PathVariable Long id,
                                                @RequestParam Double costoReal) {
        return ResponseEntity.ok(trackingService.finalizarTramo(id, costoReal));
    }

    @GetMapping("/tramos/{id}")
    public ResponseEntity<Tramo> obtenerTramo(@PathVariable Long id) {
        return ResponseEntity.ok(trackingService.obtenerPorId(id));
    }

    @GetMapping("/ruta/{rutaId}")
    public ResponseEntity<List<Tramo>> obtenerTramosPorRuta(@PathVariable Long rutaId) {
        return ResponseEntity.ok(trackingService.obtenerTramosPorRuta(rutaId));
    }
}
