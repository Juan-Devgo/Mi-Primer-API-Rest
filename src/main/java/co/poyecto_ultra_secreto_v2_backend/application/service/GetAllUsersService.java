package co.poyecto_ultra_secreto_v2_backend.application.service;

import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;
import co.poyecto_ultra_secreto_v2_backend.application.ports.in.GetAllUsersUseCase;
import co.poyecto_ultra_secreto_v2_backend.infrastructure.entity.UserEntity;
import co.poyecto_ultra_secreto_v2_backend.infrastructure.persistence.repository.UserRepositoryJPA;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

@RequiredArgsConstructor
@Service
@Transactional
public class GetAllUsersService implements GetAllUsersUseCase {

    private final UserRepositoryJPA userRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<UserDTO> getAllUsers() {
        return modelMapper.map(userRepository.findAll(), new TypeToken<List<UserDTO>>() {}.getType());
    }
}