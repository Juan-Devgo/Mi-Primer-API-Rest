package co.poyecto_ultra_secreto_v2_backend.application.service;

import co.poyecto_ultra_secreto_v2_backend.application.dto.CreateUserResponseDTO;
import co.poyecto_ultra_secreto_v2_backend.application.dto.UserDTO;
import co.poyecto_ultra_secreto_v2_backend.application.exception.BadRequestException;
import co.poyecto_ultra_secreto_v2_backend.application.ports.in.CreateUserUseCase;
import co.poyecto_ultra_secreto_v2_backend.infrastructure.entity.UserEntity;
import co.poyecto_ultra_secreto_v2_backend.infrastructure.persistence.repository.UserRepositoryJPA;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.logging.Logger;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Service
@Transactional
public class CreateUserService implements CreateUserUseCase {

    private final AppProperties appProperties;
    
    private final UserRepositoryJPA userRepository;

    private final ModelMapper modelMapper;

    @Override
    public CreateUserResponseDTO createUser(UserDTO user) {

        if(!isIdValid(user.getId())) {
            throw new BadRequestException(appProperties.getErrorInvalidId());
        }

        if (!isFirstNameValid(user.getFirstName())) {
            throw new BadRequestException(appProperties.getErrorInvalidUserFirstName());
        }

        if (!isLastNameValid(user.getLastName())) {
            throw new BadRequestException(appProperties.getErrorInvalidUserLastName());
        }

        userRepository.save(modelMapper.map(user, UserEntity.class));

        return new CreateUserResponseDTO(MessageFormat.format(appProperties.getUserCreatedCorrectly(), user.getFirstName() + user.getLastName()));
    }

    private boolean isIdValid(long id) {
        return Pattern.compile(appProperties.getIdRegex()).matcher(String.valueOf(id)).matches();
    }

    private boolean isFirstNameValid(String firstName) {
        return Pattern.compile(appProperties.getNamesRegex()).matcher(firstName).matches();
    }

    private boolean isLastNameValid(String lastName) {
        return Pattern.compile(appProperties.getNamesRegex()).matcher(lastName).matches();
    }
}