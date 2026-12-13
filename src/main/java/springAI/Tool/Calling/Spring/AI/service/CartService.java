package springAI.Tool.Calling.Spring.AI.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import springAI.Tool.Calling.Spring.AI.entity.CartItem;
import springAI.Tool.Calling.Spring.AI.entity.Product;
import springAI.Tool.Calling.Spring.AI.repository.CartItemRepository;
import springAI.Tool.Calling.Spring.AI.repository.ProductRepository;

@Service
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public CartItem addToCart(Long userId, Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Invalid quantity: " + quantity);
        }
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id:" + productId));
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product with id:" + product.getStock());
        }
        CartItem item = cartItemRepository.findByUserIdAndProductId(userId, productId)
                .orElseGet(() -> new CartItem(userId, product, 0, product.getPrice()));
        item.setQuantity(item.getQuantity() + quantity);
        return cartItemRepository.save(item);
    }

    @Transactional(readOnly = true)
    public List<CartItem> getCart(Long userId) {
        return cartItemRepository.findByUserId(userId);
    }

}
