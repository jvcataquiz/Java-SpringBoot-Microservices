package api.hitachi.drone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("api.hitachi.drone.model")
public class DroneManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(DroneManagementApplication.class, args);
	}

}
