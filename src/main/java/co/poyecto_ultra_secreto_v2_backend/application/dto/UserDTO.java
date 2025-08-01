package co.poyecto_ultra_secreto_v2_backend.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    @JsonProperty
    @NotBlank // "El ID proporcionado no es válido, debe tener 10 números."
    private Long id;

    @JsonProperty(value = "nombre")
    @NotBlank // "El nombre proporcionado es inválido, este campo es obligatorio."
    private String firstName;

    @JsonProperty(value = "apellido")
    @NotBlank // "El apellido proporcionado es inválido, este campo es obligatorio."
    private String lastName;
}