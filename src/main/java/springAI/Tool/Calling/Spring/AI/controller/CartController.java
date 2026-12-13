package springAI.Tool.Calling.Spring.AI.controller;

import springAI.Tool.Calling.Spring.AI.service.CartService;
import springAI.Tool.Calling.Spring.AI.entity.CartItem;
import springAI.Tool.Calling.Spring.AI.entity.Cartitem;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }

}
