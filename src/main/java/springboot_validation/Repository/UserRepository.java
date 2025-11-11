package springboot_validation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot_validation.Entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
}
