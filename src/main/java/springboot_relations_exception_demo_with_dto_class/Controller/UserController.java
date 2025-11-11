package springboot_relations_exception_demo_with_dto_class.Controller;

import org.springframework.web.bind.annotation.*;
import springboot_relations_exception_demo_with_dto_class.DTO.UserDTO;
import springboot_relations_exception_demo_with_dto_class.Entity.Post;
import springboot_relations_exception_demo_with_dto_class.Entity.User;
import springboot_relations_exception_demo_with_dto_class.Exception.ResourceNotFoundException;
import springboot_relations_exception_demo_with_dto_class.Repository.PostRepository;
import springboot_relations_exception_demo_with_dto_class.Repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepo;
    private final PostRepository postRepo;

    public UserController(UserRepository userRepo, PostRepository postRepo) {
        this.userRepo = userRepo;
        this.postRepo = postRepo;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        user.getPosts().forEach(p -> p.setUser(user));
        return userRepo.save(user);
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));

        List<String> titles = user.getPosts()
                .stream()
                .map(Post::getTitle)
                .collect(Collectors.toList());

        return new UserDTO(user.getId(), user.getName(), user.getEmail(), titles);
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userRepo.findAll().stream()
                .map(u -> new UserDTO(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getPosts().stream().map(Post::getTitle).collect(Collectors.toList())))
                .collect(Collectors.toList());
    }
}
