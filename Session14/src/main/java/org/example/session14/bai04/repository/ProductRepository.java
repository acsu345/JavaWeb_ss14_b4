package org.example.session14.bai04.repository;

import org.example.session14.bai04.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}