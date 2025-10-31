package api.hitachi.drone.dto;

import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Pattern;

@Data
@Builder
public class DronePayload {
    private String serialNumber;
    private String model;
    private String batteryCapacity;
    private String state;
}
