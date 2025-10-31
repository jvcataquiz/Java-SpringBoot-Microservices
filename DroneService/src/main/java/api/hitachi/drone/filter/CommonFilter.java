package api.hitachi.drone.filter;

import org.springframework.stereotype.Service;

@Service
public class CommonFilter {
    public String transitionOfStatus(String state){
        String status = null;
            switch (state) {
                case "IDLE":
                    status = "LOADING";
                    break;
                case "LOADING":
                    status = "DELIVERING";
                    break;
                case "DELIVERING":
                    status = "RETURNING";
                    break;
                case "RETURNING":
                    status = "IDLE";
                    break;
                default:
                    break;
            }
            return status;
    }

}
