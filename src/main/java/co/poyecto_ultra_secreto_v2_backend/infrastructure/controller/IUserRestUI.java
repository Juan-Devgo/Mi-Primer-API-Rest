package co.poyecto_ultra_secreto_v2_backend.infrastructure.controller;

import co.poyecto_ultra_secreto_v2_backend.application.dto.CreateUserResponseDTO;
import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface IUserRestUI {

    @PostMapping(value = "usuarios", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CreateUserResponseDTO> createUser(@Valid @RequestBody UserDTO user);

    @GetMapping(value = "usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UserDTO>> getAllUsers();
}
