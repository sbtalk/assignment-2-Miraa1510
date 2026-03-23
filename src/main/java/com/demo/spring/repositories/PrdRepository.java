package com.demo.spring.repositories;

import com.demo.spring.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrdRepository extends JpaRepository<Product,Integer> {

    List<Product> findByCategory(String category);

    List<Product> findByPriceLessThan(Double price);
}
