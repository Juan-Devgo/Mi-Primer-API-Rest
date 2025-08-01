package co.poyecto_ultra_secreto_v2_backend.infrastructure.controller;

import co.poyecto_ultra_secreto_v2_backend.application.dto.CreateUserResponseDTO;
import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;
import co.poyecto_ultra_secreto_v2_backend.application.ports.in.CreateUserUseCase;
import co.poyecto_ultra_secreto_v2_backend.application.ports.in.GetAllUsersUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController implements IUserRestUI {

    private final CreateUserUseCase createUserUseCase;

    private final GetAllUsersUseCase getAllUsersUseCase;

    private static final Logger LOGGER = Logger.getLogger(UserController.class.getName());

    @Override
    public ResponseEntity<CreateUserResponseDTO> createUser(UserDTO user) {
        LOGGER.info("Consulta Http detectada: Creando un usuario...");
        return new ResponseEntity<>(createUserUseCase.createUser(user), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        LOGGER.info("Consulta Http detectada: Obteniendo lista de usuarios...");
        return new ResponseEntity<>(getAllUsersUseCase.getAllUsers(), HttpStatus.OK);
    }
}
