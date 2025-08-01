package co.poyecto_ultra_secreto_v2_backend.application.ports.out;

import co.poyecto_ultra_secreto_v2_backend.domain.model.User;

import java.util.List;

public interface IUserRepository {

    void createUser(User user);

    List<User> getAllUsers();

    List<User> getUsersByName(String firstName, String lastName);
}