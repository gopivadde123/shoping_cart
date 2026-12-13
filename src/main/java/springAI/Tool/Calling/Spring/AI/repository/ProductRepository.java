package springAI.Tool.Calling.Spring.AI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import springAI.Tool.Calling.Spring.AI.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBynameIgnoreCase(String name);
}
