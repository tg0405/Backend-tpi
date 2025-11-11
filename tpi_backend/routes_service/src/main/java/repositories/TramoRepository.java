package repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import models.Tramo;
import java.util.UUID;

@Repository
public interface TramoRepository extends JpaRepository<Tramo, UUID> {
    
}