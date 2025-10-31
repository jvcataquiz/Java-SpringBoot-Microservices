package api.hitachi.drone.component;

import api.hitachi.drone.constant.DroneStateStatus;
import api.hitachi.drone.filter.CommonFilter;
import api.hitachi.drone.model.DroneDao;
import api.hitachi.drone.repository.DroneRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@EnableScheduling
@Slf4j
public class ScheduleTask {
    @Autowired
    private DroneRepository droneRepository;

    @Autowired
    private CommonFilter filter;

    @Value("${api.hitachi.battery-capacity-limit}")
    private int batteryCapacityLimit;

    @Scheduled(cron = "30 * * * * ?")
    public void updateDroneStates() {
        List<DroneDao> drones = droneRepository.findAll();
        for (DroneDao drone : drones) {
            drone.setState(DroneStateStatus.valueOf(filter.transitionOfStatus(drone.getState().toString())));
            BigDecimal batteryPercentage = drone.getBatteryCapacity();
            if(batteryPercentage != null && batteryPercentage.compareTo(BigDecimal.ZERO) != 0){
                BigDecimal decrease = new BigDecimal("2");
                BigDecimal newBatteryPercentage = batteryPercentage.subtract(decrease);
                drone.setBatteryCapacity(newBatteryPercentage.setScale(2, RoundingMode.HALF_UP));
                log.info("Starting Saving drone {}", drone);
                droneRepository.saveAndFlush(drone);
                log.info("Save Successfully...");
            }
            }
        }
}
