package springboot_validation_relations_exception_dto.customValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = RoleValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRole {
    String message() default "Invalid role. Must be ADMIN, USER, or DEV.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
