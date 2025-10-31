package api.hitachi.drone.controller;


import api.hitachi.drone.service.DroneClientService;
import api.hitachi.drone.service.Shape;
import api.hitachi.drone.service.impl.Rectangle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/management/drone/client")
public class DroneClientController {

    @Autowired
    private DroneClientService service;

//    @Autowired
//    private Shape shape;

    @GetMapping("/test")
    public Object testOnly(){
        return "Hello tested";
    }
      @GetMapping("/allAvailableDrone")
      public Object getAllAvailableDrone(){
        return service.getAllAvailableDrone();
    }


    @GetMapping("/shape")
    public Object testShape(){

        Shape rec = new Rectangle(5, 2 );

        return rec.getArea();
    }

}
