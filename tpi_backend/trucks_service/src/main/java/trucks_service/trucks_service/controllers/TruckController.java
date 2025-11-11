package trucks_service.trucks_service.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import models.Truck;
import services.TruckService;

@RestController
@RequestMapping("/api/trucks")
@RequiredArgsConstructor
public class TruckController {
    private final TruckService truckService;

    @GetMapping
    public List<Truck> getAll() {
        return truckService.getAll();
    }

    @GetMapping("/{id}")
    public Truck getById(@PathVariable Long id) {
        return truckService.getById(id);
    }

    @PostMapping
    public Truck create(@RequestBody Truck truck) {
        return truckService.create(truck);
    }

    @PutMapping("/{id}")
    public Truck update(@PathVariable Long id, @RequestBody Truck truck) {
        return truckService.update(id, truck);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        truckService.delete(id);
    }

    @GetMapping("/disponibles")
    public List<Truck> getDisponibles() {
        return truckService.getDisponibles();
    }
}
