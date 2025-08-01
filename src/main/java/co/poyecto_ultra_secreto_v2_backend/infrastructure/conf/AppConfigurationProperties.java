package co.poyecto_ultra_secreto_v2_backend.infrastructure.conf;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "config")
public class AppConfigurationProperties {

    private String idRegex;

    private String namesRegex;

    private String userCreatedCorrectly;

    private String errorInvalidId;

    private String errorUserFirstNameBlankOrNull;

    private String errorUserLastNameBlankOrNull;

    private String errorInvalidUserFirstName;

    private String errorInvalidUserLastName;
}
