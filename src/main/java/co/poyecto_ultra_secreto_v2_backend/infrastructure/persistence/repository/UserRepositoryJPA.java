package co.poyecto_ultra_secreto_v2_backend.infrastructure.persistence.repository;

import co.poyecto_ultra_secreto_v2_backend.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepositoryJPA extends JpaRepository<UserEntity, Long> {
    @Query("""
    SELECT u FROM UserEntity u
    WHERE u.firstName ILIKE CONCAT('%', :firstName, '%')
       OR u.lastName ILIKE CONCAT('%', :lastName, '%')
""")
    List<UserEntity> findAllByName(@Param("firstName") String firstName, @Param("lastName") String lastName);
}