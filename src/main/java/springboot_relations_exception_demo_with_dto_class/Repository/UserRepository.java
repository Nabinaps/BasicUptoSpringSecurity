package springboot_relations_exception_demo_with_dto_class.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot_relations_exception_demo_with_dto_class.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
