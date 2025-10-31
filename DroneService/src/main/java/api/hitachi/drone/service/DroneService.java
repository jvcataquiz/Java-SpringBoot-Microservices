package api.hitachi.drone.service;

import api.hitachi.drone.constant.DroneStateStatus;
import api.hitachi.drone.constant.ModelConstant;
import api.hitachi.drone.dto.DronePayload;
import api.hitachi.drone.dto.MedicationPayload;
import api.hitachi.drone.exception.ResourceNotFoundException;
import api.hitachi.drone.model.DroneDao;
import api.hitachi.drone.model.MedicationDao;
import api.hitachi.drone.repository.DroneRepository;
import api.hitachi.drone.repository.MedicationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.*;

@Service
@Slf4j
public class DroneService {

    @Autowired
    private DroneRepository droneRepository;
    @Autowired
    private MedicationRepository medicationRepository;

    @Value("${api.hitachi.battery-capacity-limit}")
    private int batteryCapacityLimit;

    @Transactional
    public Object registerDroneDetails(DronePayload dronePayload) {
        try{
            DroneDao drone  = mappedDroneDetailsToDatabase(dronePayload);
            droneRepository.save(drone);
        }catch(Exception e){
            log.info("An error encountered in registerDroneDetails: " + e.getMessage());
            return e;
        }
        Map<String, Boolean> response = new HashMap<>();
        response.put("Drone Registered Successfully", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }


    public Object loadingDronesBySerialNumber(String serialNumber, MedicationPayload payload) {
        try {
            Optional<DroneDao> drone = droneRepository.findBySerialNumber(serialNumber);
            if (drone.isPresent()) {
                Float capacity =drone.get().getModel().getCapacity();
                Float requestBatteryCapacity =  Float.valueOf(payload.getBatteryCapacity());
                if(requestBatteryCapacity <= capacity * (batteryCapacityLimit/100)){
                    throw new IllegalArgumentException("Battery capacity is less than or equal to 25% of the battery's capacity. Cannot register the drone.");
                }
                drone.get().setBatteryCapacity(new BigDecimal(payload.getBatteryCapacity()));
                droneRepository.saveAndFlush(drone.get());
                MedicationDao medication = mappedMedicationDetailsToDatabase(payload, drone.get());
                medicationRepository.save(medication);
                Map<String, Boolean> response = new HashMap<>();
                response.put("Medication Loaded Successfully", Boolean.TRUE);
                return ResponseEntity.ok(response);
            }
            throw new ResourceNotFoundException("Serial Number is not found");
        } catch(Exception e){
                log.info("An error encountered in registerDroneDetails: " + e.getMessage());
                return e;
            }

    }

    private DroneDao mappedDroneDetailsToDatabase(DronePayload dronePayload) {
        ModelConstant model =   ModelConstant.valueOf(dronePayload.getModel().toUpperCase());
        Float capacity = model.getCapacity();
        Float requestBatteryCapacity =  Float.valueOf(dronePayload.getBatteryCapacity());
        if(requestBatteryCapacity <= capacity * (batteryCapacityLimit/100)){
            throw new IllegalArgumentException("Battery capacity is less than or equal to 25% of the battery's capacity. Cannot register the drone.");
        }
        return DroneDao.builder()
                .serialNumber(dronePayload.getSerialNumber())
                .weight(capacity)
                .model(ModelConstant.valueOf(dronePayload.getModel()))
                .batteryCapacity(new BigDecimal(dronePayload.getBatteryCapacity()))
                .state(DroneStateStatus.valueOf(dronePayload.getState()))
                .createDate(new Date(System.currentTimeMillis()))
                .build();
    }
    private MedicationDao mappedMedicationDetailsToDatabase(MedicationPayload dronePayload, DroneDao drone) {
        return MedicationDao.builder()
                .name(dronePayload.getName())
                .image(dronePayload.getImage())
                .code(dronePayload.getCode())
                .weight(dronePayload.getWeight())
             //   .drone(drone)
                .build();
    }

    public Object getDroneBatteryBySerialNumber(String serialNumber) {
        try {
            Optional<DroneDao> data = droneRepository.findBySerialNumber(serialNumber);
            if(data.isPresent()){
                Map<String, String> response = new HashMap<>();
                response.put("Serial Number", data.get().getSerialNumber());
                response.put("Battery Percentage", data.get().getBatteryCapacity().toString());
                return ResponseEntity.ok(response);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    public Object getAllDronesBatteryInformation() {
        try {
        Map<String, String> response = new HashMap<>();
        droneRepository.findAll().stream().forEach(drone -> {
                response.put(drone.getSerialNumber(), String.valueOf(drone.getBatteryCapacity()));
        });
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    public Object getAllDronesFreeForLoading() {
        return droneRepository.findAllByState(DroneStateStatus.LOADING);
    }

    public Object getMedicationInformation(String serialNumber) {
        try {
            Optional<DroneDao> data = droneRepository.findBySerialNumber(serialNumber);
            if(data.isPresent()){
                return ResponseEntity.ok(data.get().getMedication());
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
}
