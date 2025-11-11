package springboot_validation_relations_exception_dto.service;

import org.springframework.stereotype.Service;
import springboot_validation_relations_exception_dto.dto.UserDTO;
import springboot_validation_relations_exception_dto.entity.Department;
import springboot_validation_relations_exception_dto.entity.User;
import springboot_validation_relations_exception_dto.exceptionHandler.ResourceNotFoundException;
import springboot_validation_relations_exception_dto.repositories.DepartmentRepository;
import springboot_validation_relations_exception_dto.repositories.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public UserServiceImpl(UserRepository userRepository, DepartmentRepository departmentRepository) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public User createUser(UserDTO dto) {
        Department dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setDepartment(dept);

        return userRepository.save(user);
    }

    @Override
    public User updateUser(UserDTO dto) {
        User existingUser = userRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setRole(dto.getRole());

        return userRepository.save(existingUser);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
