package api.hitachi.drone.service;

import api.hitachi.drone.constant.RestTemplateProperties;
import api.hitachi.drone.dto.DronePayload;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
@RunWith(MockitoJUnitRunner.class)
public class DroneClientServiceTest {

    @InjectMocks
   private DroneClientService droneClientService;

    @Mock
    private RestTemplateProperties properties;

    @Mock
    private RestTemplateService restTemplateService;

    @Before
    public void setup(){
        Mockito.when(properties.getUrl()).thenReturn("www.sample.com");
        ReflectionTestUtils.setField(droneClientService, "freeLoadingUrl", "www.sample.com");

    }

    @Test
    public void getAllAvailableDrone(){
        Mockito.when(restTemplateService.getForObject(any())).thenReturn(createResponse());
        Assert.assertNotNull(droneClientService.getAllAvailableDrone());

    }

    @Test
    public void getAllAvailableDrone_Exception(){
        Mockito.when(restTemplateService.getForObject(any())).thenThrow(NullPointerException.class);

        assertThrows(Exception.class, () -> droneClientService.getAllAvailableDrone());
    }

    private Object createResponse() {
        return DronePayload.builder().batteryCapacity("75.5")
                .serialNumber("DRONE1")
                .build();
    }
}

