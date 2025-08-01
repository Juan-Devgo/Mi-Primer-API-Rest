package co.poyecto_ultra_secreto_v2_backend.application.service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppProperties {

    private String idRegex;

    private String namesRegex;

    private String userCreatedCorrectly;

    private String errorInvalidId;

    private String errorUserFirstNameBlankOrNull;

    private String errorUserLastNameBlankOrNull;

    private String errorInvalidUserFirstName;

    private String errorInvalidUserLastName;
}
