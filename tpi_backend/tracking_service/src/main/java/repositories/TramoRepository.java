package repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import models.Tramo;

public interface TramoRepository extends JpaRepository<Tramo, Long> {
    List<Tramo> findByRutaId(Long rutaId);
}