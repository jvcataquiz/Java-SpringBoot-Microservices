package api.hitachi.drone.dto;

import lombok.Data;

@Data
public class MedicationPayload {

    private String name;
    private Float weight;

    private String code;

    private String image;
}
