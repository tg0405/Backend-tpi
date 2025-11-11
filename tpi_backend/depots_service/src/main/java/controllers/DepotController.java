package controllers;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import models.Depot;
import services.DepotService;

@RestController
@RequestMapping("/api/depots")
@RequiredArgsConstructor
public class DepotController {
    private final DepotService depotService;

    @GetMapping
    public List<Depot> getAll() {
        return depotService.getAll();
    }

    @GetMapping("/{id}")
    public Depot getById(@PathVariable Long id) {
        return depotService.getById(id);
    }

    @PostMapping
    public Depot create(@RequestBody Depot depot) {
        return depotService.create(depot);
    }

    @PutMapping("/{id}")
    public Depot update(@PathVariable Long id, @RequestBody Depot depot) {
        return depotService.update(id, depot);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        depotService.delete(id);
    }
}
