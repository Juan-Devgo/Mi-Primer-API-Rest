package co.poyecto_ultra_secreto_v2_backend.infrastructure.conf;

import co.poyecto_ultra_secreto_v2_backend.application.service.AppProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(value = AppConfigurationProperties.class)
public class AppConfiguration {

    @Bean
    public AppProperties appProperties(AppConfigurationProperties appConfigurationProperties) {
        return AppProperties.builder()
                .idRegex(appConfigurationProperties.getIdRegex())
                .namesRegex(appConfigurationProperties.getNamesRegex())
                .userCreatedCorrectly(appConfigurationProperties.getUserCreatedCorrectly())
                .errorInvalidId(appConfigurationProperties.getErrorInvalidId())
                .errorUserFirstNameBlankOrNull(appConfigurationProperties.getErrorUserFirstNameBlankOrNull())
                .errorUserLastNameBlankOrNull(appConfigurationProperties.getErrorUserLastNameBlankOrNull())
                .errorInvalidUserFirstName(appConfigurationProperties.getErrorInvalidUserFirstName())
                .errorInvalidUserLastName(appConfigurationProperties.getErrorInvalidUserLastName())
                .build();
    }
}