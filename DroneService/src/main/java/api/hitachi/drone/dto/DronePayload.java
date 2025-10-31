package api.hitachi.drone.dto;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Pattern;

@Data
public class DronePayload {

    @Max(value = 100, message = "Serial Number should be less than 100")
    private String serialNumber;

    @Pattern(regexp = "LIGHTWEIGHT|MIDDLEWEIGHT|CRUISERWEIGHT|HEAVYWEIGHT", message = "Model should be LIGHTWEIGHT, MIDDLEWEIGHT, CRUISERWEIGHT or HEAVYWEIGHT")
    private String model;

    private String batteryCapacity;

    @Pattern(regexp = "IDLE|LOADING|LOADED|DELIVERING|DELIVERED|RETURNING", message = "State should be IDLE, LOADING, LOADED, DELIVERING, DELIVERED, RETURNING")
    private String state;
}
