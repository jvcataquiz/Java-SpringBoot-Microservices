package api.hitachi.drone.model;

import api.hitachi.drone.constant.DroneStateStatus;
import api.hitachi.drone.constant.ModelConstant;
import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Builder
@Entity
@Table(name = "drone_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DroneDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "serial_number")
    private String serialNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "model")
    private ModelConstant model;

    private Float weight;

    @Column(name = "battery_capacity", precision = 10, scale = 2)
    private BigDecimal batteryCapacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private DroneStateStatus state;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medication_id")
    private MedicationDao medication;

    @Column(name = "create_dt")
    private Date createDate;


}
