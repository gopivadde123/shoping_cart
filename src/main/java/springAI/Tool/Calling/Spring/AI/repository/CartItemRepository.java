package springAI.Tool.Calling.Spring.AI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

import springAI.Tool.Calling.Spring.AI.entity.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByUserIdAndProductId(
            Long userId, Long productId);

    List<CartItem> findByUserId(Long userId);
}