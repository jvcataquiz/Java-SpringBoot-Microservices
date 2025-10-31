package api.hitachi.drone.repository;

import api.hitachi.drone.model.MedicationDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicationRepository extends JpaRepository<MedicationDao, Long> {
}
