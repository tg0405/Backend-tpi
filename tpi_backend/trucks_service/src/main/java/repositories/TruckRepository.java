package repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import models.Truck;
import java.util.List;

public interface TruckRepository extends JpaRepository<Truck, Long>{
    List<Truck> findByDisponible(Boolean disponible);
    boolean existsByDominio(String dominio);
}
