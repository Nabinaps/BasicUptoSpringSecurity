package springboot_validation_relations_exception_dto.dto;
import jakarta.validation.constraints.*;
import lombok.Data;
import springboot_validation_relations_exception_dto.customValidator.ValidRole;
import springboot_validation_relations_exception_dto.validationInterface.OnCreate;
import springboot_validation_relations_exception_dto.validationInterface.OnUpdate;

@Data
public class UserDTO {

    @NotNull(groups = OnUpdate.class, message = "ID is required for update")
    private Long id;

    @NotEmpty(groups = OnCreate.class, message = "Name cannot be empty")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    @ValidRole
    private String role;

    @NotNull(message = "Department ID cannot be null")
    private Long departmentId;
}
