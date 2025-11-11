package springboot_relations_exception_demo_with_dto_class.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot_relations_exception_demo_with_dto_class.Entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
}
