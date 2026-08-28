package student.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import student.demo.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsernameHash(String usernameHash);
}
