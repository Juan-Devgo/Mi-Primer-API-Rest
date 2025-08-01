package co.poyecto_ultra_secreto_v2_backend.infrastructure.persistence.repository;

import co.poyecto_ultra_secreto_v2_backend.application.ports.out.IUserRepository;
import co.poyecto_ultra_secreto_v2_backend.domain.model.User;
import co.poyecto_ultra_secreto_v2_backend.infrastructure.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements IUserRepository {

    private final UserRepositoryJPA userRepositoryJPA;

    private final ModelMapper modelMapper;

    @Override
    public void createUser(User user) {
        userRepositoryJPA.save(modelMapper.map(user, UserEntity.class));
    }

    @Override
    public List<User> getAllUsers() {
        return modelMapper.map(userRepositoryJPA.findAll(), new TypeToken<List<User>>() {}.getType());
    }

    @Override
    public List<User> getUsersByName(String firstName, String lastName) {
        return modelMapper.map(userRepositoryJPA.findAllByName(firstName, lastName),
                new TypeToken<List<User>>() {}.getType());
    }
}
