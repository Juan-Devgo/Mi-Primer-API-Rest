package co.poyecto_ultra_secreto_v2_backend.application.ports.in;

import co.poyecto_ultra_secreto_v2_backend.application.dto.CreateUserResponseDTO;
import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;

public interface CreateUserUseCase {

    CreateUserResponseDTO createUser(UserDTO user);
}