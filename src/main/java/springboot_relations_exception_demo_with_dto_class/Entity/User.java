package springboot_relations_exception_demo_with_dto_class.Entity;

import jakarta.persistence.*;
import lombok.*;
import springboot_relations_exception_demo_with_dto_class.Entity.Post;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Post> posts;
}
