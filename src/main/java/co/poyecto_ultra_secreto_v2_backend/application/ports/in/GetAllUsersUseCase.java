package co.poyecto_ultra_secreto_v2_backend.application.ports.in;

import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;

import java.util.List;

public interface GetAllUsersUseCase {

    List<UserDTO> getAllUsers();
}