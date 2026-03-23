package com.demo.spring.services;

import com.demo.spring.entity.Product;
import com.demo.spring.repositories.PrdRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final PrdRepository productRepository;

    public ProductService(PrdRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> getProductsCheaperThan(Double price) {
        return productRepository.findByPriceLessThan(price);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getOnePrd(Long id) {
        return productRepository.findById(id.intValue()).get();
    }
}