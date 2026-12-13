package springAI.Tool.Calling.Spring.AI.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springAI.Tool.Calling.Spring.AI.entity.Order;
import springAI.Tool.Calling.Spring.AI.entity.OrderItem;
import springAI.Tool.Calling.Spring.AI.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import springAI.Tool.Calling.Spring.AI.entity.CartItem;
import springAI.Tool.Calling.Spring.AI.repository.CartItemRepository;
import springAI.Tool.Calling.Spring.AI.repository.OrderRepository;
import springAI.Tool.Calling.Spring.AI.repository.ProductRepository;

@Service
public class OrderService {
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(CartItemRepository cartItemRepository, OrderRepository orderRepository,
            ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public Order placeOrder(Long userId) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty for user with id:" + userId);
        }
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus("CONFIRMED");
        order.setCreatedAt(LocalDateTime.now());
        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            Product product = productRepository.findById(cartItem.getProduct().getId())
                    .orElseThrow();
            if (product.getStock() < cartItem.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for product with id:" + product.getId());
            }
            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepository.save(product);

            BigDecimal lineTotal = cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity()));
            total = total.add(lineTotal);

            orderItems.add(
                    new OrderItem(product.getId(), product.getName(), cartItem.getQuantity(), cartItem.getPrice()));

        }
        order.setItems(orderItems);
        order.setTotalPrice(total);

        Order savedOrder = orderRepository.save(order);
        cartItemRepository.deleteAll(cartItems);
        return orderRepository.save(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

}
