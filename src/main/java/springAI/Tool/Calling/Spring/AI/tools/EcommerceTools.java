package springAI.Tool.Calling.Spring.AI.tools;

import java.math.BigDecimal;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import springAI.Tool.Calling.Spring.AI.service.ProductService;
import springAI.Tool.Calling.Spring.AI.entity.Product;
import springAI.Tool.Calling.Spring.AI.service.CartService;
import springAI.Tool.Calling.Spring.AI.entity.CartItem;
import springAI.Tool.Calling.Spring.AI.service.OrderService;
import springAI.Tool.Calling.Spring.AI.entity.Order;

@Component
public class EcommerceTools {
    private static final Logger log = LoggerFactory.getLogger(EcommerceTools.class);
    private ProductService productService;
    private CartService cartService;
    private OrderService orderService;

    public EcommerceTools(ProductService productService, CartService cartService, OrderService orderService) {
        this.productService = productService;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @Tool(name = "findProduct", description = """
              Find one ecommerce product by its name.
              Use this when the user identifies a specific product.
              Returns product id, name, price and stock.
            """)
    public Product findProduct(@ToolParam(description = "Product Name") String productName) {
        log.info("Finding product with name: {}", productName);
        return productService.findProduct(productName);
    }

    @Tool(name = "searchProducts", description = """
             Search products using a keyword and optional maximum price.
             Use this when the user asks for product recommendations.
             the cheapest product, the best option, or gives a budget.
            """)
    public List<Product> searchProducts(
            @ToolParam(description = "Search keyword, for example headphones") String keyword,
            @ToolParam(description = "Maximum price. Use null when there is no budget") BigDecimal maxPrice) {
        log.info("Searching products with keyword: {} and maxPrice: {}", keyword, maxPrice);
        return productService.searchProducts(keyword, maxPrice);
    }

    @Tool(name = "addToCart", description = """
             Add a product to the user's shopping cart.
             Use the product ID returned by findProduct or searchProducts.
            """)
    public CartItem addToCart(@ToolParam(description = "Logged-in user ID") Long userId,
            @ToolParam(description = "Product ID") Long productId,
            @ToolParam(description = "Quantity") Integer quantity) {
        log.info("Adding product with ID: {} to cart for user ID: {} with quantity: {}", productId, userId, quantity);
        return cartService.addToCart(userId, productId, quantity);
    }

    @Tool(name = "getCart", description = """
             Get all items currently in the user's shopping cart.
            """)
    public List<CartItem> getCart(@ToolParam(description = "Logged-in user ID") Long userId) {
        log.info("Getting cart for user ID: {}", userId);
        return cartService.getCart(userId);
    }

    @Tool(name = "placeOrder", description = """
              Place an order using all items currently in the user's cart.
              Only call this after the user explicitly requests checkout,
              purchase, or order placement.
            """)
    public Order placeOrder(@ToolParam(description = "Logged-in user ID") Long userId) {
        log.info("Placing order for user ID: {}", userId);
        return orderService.placeOrder(userId);
    }
}
