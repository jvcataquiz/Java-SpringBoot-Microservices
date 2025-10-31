package api.hitachi.drone.repository;

import api.hitachi.drone.constant.DroneStateStatus;
import api.hitachi.drone.model.DroneDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DroneRepository extends JpaRepository<DroneDao, Long> {
    Optional<DroneDao> findBySerialNumber(String serialNumber);
    List<DroneDao> findAllByState(DroneStateStatus state);
}
