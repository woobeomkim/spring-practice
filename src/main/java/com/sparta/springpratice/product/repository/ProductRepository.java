package com.sparta.springpratice.product.repository;

import com.sparta.springpratice.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
