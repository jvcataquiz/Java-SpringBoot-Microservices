package api.hitachi.drone.model;

import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "medication")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicationDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Float weight;

    private String code;

    private String image;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn (name="drone_id")
    private DroneDao drone;

    @Column(name = "create_dt")
    private Date createDate;

}
