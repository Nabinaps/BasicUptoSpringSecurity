package springboot_validation_relations_exception_dto.controller;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import springboot_validation_relations_exception_dto.dto.UserDTO;
import springboot_validation_relations_exception_dto.entity.User;
import springboot_validation_relations_exception_dto.service.UserService;
import springboot_validation_relations_exception_dto.validationInterface.OnCreate;
import springboot_validation_relations_exception_dto.validationInterface.OnUpdate;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@Validated(OnCreate.class) @RequestBody UserDTO dto) {
        return userService.createUser(dto);
    }

    @PutMapping
    public User updateUser(@Validated(OnUpdate.class) @RequestBody UserDTO dto) {
        return userService.updateUser(dto);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
