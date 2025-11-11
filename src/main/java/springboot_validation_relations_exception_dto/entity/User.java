package springboot_validation_relations_exception_dto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String role;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
