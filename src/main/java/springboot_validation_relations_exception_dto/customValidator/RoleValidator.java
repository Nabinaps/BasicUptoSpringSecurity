package springboot_validation_relations_exception_dto.customValidator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class RoleValidator implements ConstraintValidator<ValidRole, String> {

    private final List<String> validRoles = List.of("ADMIN", "USER", "DEV");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return validRoles.contains(value.toUpperCase());
    }
}
