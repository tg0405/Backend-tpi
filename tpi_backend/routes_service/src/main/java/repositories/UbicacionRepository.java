package repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import models.Ubicacion;
import java.util.UUID;

public interface UbicacionRepository extends JpaRepository<Ubicacion, UUID> {
}
