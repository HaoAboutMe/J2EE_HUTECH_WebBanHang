package com.example.webbanhang0602.service;

import com.example.webbanhang0602.models.Product;
import com.example.webbanhang0602.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class ProductService
{
    ProductRepository productRepository;

    // Create
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Read - Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Read - Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Update
    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());
        product.setDescription(productDetails.getDescription());
        product.setImageUrl(productDetails.getImageUrl());
        product.setCategory(productDetails.getCategory());
        product.setHasDiscount(productDetails.isHasDiscount());
        product.setDiscountPercentage(productDetails.getDiscountPercentage());

        return productRepository.save(product);
    }

    // Delete
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productRepository.delete(product);
    }

    // Delete by ID
    public void deleteProductById(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    // Check if product exists
    public boolean existsById(Long id) {
        return productRepository.existsById(id);
    }

    // Count all products
    public long countProducts() {
        return productRepository.count();
    }
}
