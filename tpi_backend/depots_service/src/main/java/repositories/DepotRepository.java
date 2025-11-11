package repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import models.Depot;

public interface DepotRepository extends JpaRepository<Depot, Long> {
}
