package services;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import models.Depot;
import repositories.DepotRepository;

@Service
@RequiredArgsConstructor
public class DepotService {
    private final DepotRepository depotRepository;

    public List<Depot> getAll() {
        return depotRepository.findAll();
    }

    public Depot getById(Long id) {
        return depotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depósito no encontrado con id " + id));
    }

    public Depot create(Depot depot) {
        return depotRepository.save(depot);
    }

    public Depot update(Long id, Depot updatedDepot) {
        Depot existing = getById(id);
        existing.setNombre(updatedDepot.getNombre());
        existing.setDireccion(updatedDepot.getDireccion());
        existing.setLatitud(updatedDepot.getLatitud());
        existing.setLongitud(updatedDepot.getLongitud());
        existing.setCostoEstadiaDiario(updatedDepot.getCostoEstadiaDiario());
        return depotRepository.save(existing);
    }

    public void delete(Long id) {
        depotRepository.deleteById(id);
    }
}
