package springboot_validation.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data // Lombok generates getters/setters/toString automatically
public class UserDTO {

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, message = "Name should have at least 3 characters")
    private String name;

    @Email(message = "Email must be valid")
    @NotEmpty(message = "Email cannot be empty")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    private String role;
}
