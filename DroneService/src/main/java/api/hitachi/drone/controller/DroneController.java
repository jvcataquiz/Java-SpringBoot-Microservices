package api.hitachi.drone.controller;


import api.hitachi.drone.dto.DronePayload;
import api.hitachi.drone.dto.MedicationPayload;
import api.hitachi.drone.exception.ResourceNotFoundException;
import api.hitachi.drone.model.DroneDao;
import api.hitachi.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/management/drone")
public class DroneController {

    @Autowired private DroneService service;

    @GetMapping("/test")
    public Object testOnly(){
        return "Hello tested";
    }

    @PostMapping("/droneRegistration")
    public Object registerDroneDetails(@RequestBody DronePayload dronePayload){
        return service.registerDroneDetails(dronePayload);
    }

    @PostMapping("/loadingDrones")
    public Object loadingDronesBySerialNumber(@RequestParam String serialNumber, @RequestBody MedicationPayload payLoad){
        return service.loadingDronesBySerialNumber(serialNumber, payLoad);
    }

    @GetMapping("/freeForLoading")
    public Object getAllDronesFreeForLoading(){
        return service.getAllDronesFreeForLoading();
    }

    @GetMapping("/getBatteryInformation")
    public Object getBatteryInformation(@RequestParam String serialNumber){
        return service.getDroneBatteryBySerialNumber(serialNumber);
    }

    @GetMapping("/getMedicationInformation")
    public Object getMedicationInformation(@RequestParam String serialNumber){
        return service.getMedicationInformation(serialNumber);
    }
}
