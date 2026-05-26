package com.example.SpringMVCThymeleafCRUD.repository;

import com.example.SpringMVCThymeleafCRUD.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByCategory(String category);

    boolean existsByName(String name);
}
