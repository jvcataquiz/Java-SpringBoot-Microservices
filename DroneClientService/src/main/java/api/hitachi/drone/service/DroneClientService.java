package api.hitachi.drone.service;

import api.hitachi.drone.constant.RestTemplateProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class DroneClientService {

    @Autowired
    private RestTemplateService restTemplateService;

    @Autowired
    private RestTemplateProperties properties;

    @Value("${config.data.api.free-for-loading}")
    private String freeLoadingUrl;

    public Object getAllAvailableDrone() {
        try{
            String url = properties.getUrl().concat(freeLoadingUrl);
            log.info("Starting getAllAvailableDrone method with url {}", url);
            return ResponseEntity.ok(restTemplateService.getForObject(url));
        }catch(Exception e){
            log.info("An error encountered in getAllAvailableDrone: " + e.getMessage());
            throw e;



        }
    }

}
