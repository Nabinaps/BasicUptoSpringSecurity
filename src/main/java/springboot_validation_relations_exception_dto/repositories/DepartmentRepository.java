package springboot_validation_relations_exception_dto.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import springboot_validation_relations_exception_dto.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
