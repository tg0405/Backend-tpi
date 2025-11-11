package repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import models.Container;
import models.EstadoContenedor;

public interface ContainerRepository extends JpaRepository<Container, Long>{
    List<Container> findByEstado(EstadoContenedor estado);
}
