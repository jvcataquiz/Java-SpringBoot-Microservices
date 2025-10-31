package api.hitachi.drone.constant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "config.data.rest.template")
@Data
@NoArgsConstructor
public class RestTemplateProperties {
    private String baseUrl;
    private String port;
    private String basePath;

    public RestTemplateProperties(String baseUrl, String port, String basePath) {
        this.baseUrl = baseUrl;
        this.port = port;
        this.basePath = basePath;
    }

    public String getUrl() {
        if (!baseUrl.endsWith(":")) {
            baseUrl += ":";
        }
        return baseUrl + port + basePath;
    }
}
