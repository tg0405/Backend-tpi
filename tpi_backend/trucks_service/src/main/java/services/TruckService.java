package services;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import models.Truck;
import repositories.TruckRepository;

@Service
@RequiredArgsConstructor
public class TruckService {
    private final TruckRepository truckRepository;

    public List<Truck> getAll() {
        return truckRepository.findAll();
    }

    public Truck getById(Long id) {
        return truckRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado con id " + id));
    }

    public Truck create(Truck truck) {
        if (truckRepository.existsByDominio(truck.getDominio())) {
            throw new RuntimeException("Ya existe un camión con dominio " + truck.getDominio());
        }
        truck.setDisponible(true); // Por defecto disponible al crear
        return truckRepository.save(truck);
    }

    public Truck update(Long id, Truck updatedTruck) {
        Truck existing = getById(id);
        existing.setNombreTransportista(updatedTruck.getNombreTransportista());
        existing.setTelefono(updatedTruck.getTelefono());
        existing.setCapacidadPeso(updatedTruck.getCapacidadPeso());
        existing.setCapacidadVolumen(updatedTruck.getCapacidadVolumen());
        existing.setDisponible(updatedTruck.getDisponible());
        existing.setCostoBasePorKm(updatedTruck.getCostoBasePorKm());
        existing.setConsumoPorKm(updatedTruck.getConsumoPorKm());
        return truckRepository.save(existing);
    }

    public void delete(Long id) {
        truckRepository.deleteById(id);
    }

    public List<Truck> getDisponibles() {
        return truckRepository.findByDisponible(true);
    }
}
