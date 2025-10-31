package api.hitachi.drone.dto;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Pattern;

@Data
public class MedicationPayload {

    @Pattern(regexp = "^[a-zA-Z0-9-_]+$", message = "Name can only contain letters, numbers, hyphens (-), and underscores (_)!")
    private String name;

    @Max(value = 1000, message = "Weight limit should be less than 1000")
    private Float weight;

    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Cond can only contain letters, and numbers!")
    private String code;

    private String image;

    private String batteryCapacity;
}
