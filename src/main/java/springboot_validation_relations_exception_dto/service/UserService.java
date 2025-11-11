package springboot_validation_relations_exception_dto.service;

import springboot_validation_relations_exception_dto.dto.UserDTO;
import springboot_validation_relations_exception_dto.entity.User;

import java.util.List;

public interface UserService {
    User createUser(UserDTO dto);
    User updateUser(UserDTO dto);
    List<User> getAllUsers();
    User getUserById(Long id);
}
