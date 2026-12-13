package springAI.Tool.Calling.Spring.AI.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springAI.Tool.Calling.Spring.AI.entity.Product;
import springAI.Tool.Calling.Spring.AI.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public Product findProduct(String productName) {
        return productRepository.findBynameIgnoreCase(productName)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
    }

}
