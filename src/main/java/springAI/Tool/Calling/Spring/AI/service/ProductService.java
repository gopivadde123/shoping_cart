package springAI.Tool.Calling.Spring.AI.service;

import java.util.List;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springAI.Tool.Calling.Spring.AI.entity.Product;
import springAI.Tool.Calling.Spring.AI.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public Product findProduct(String productName) {
        return productRepository.findBynameIgnoreCase(productName)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
    }

    public List<Product> searchProducts(String keyword, BigDecimal maxPrice) {
        List<Product> products = productRepository.findAll();
        var filteredProducts = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase())
                        && (maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0))
                .toList();
        return filteredProducts;
    }

}
