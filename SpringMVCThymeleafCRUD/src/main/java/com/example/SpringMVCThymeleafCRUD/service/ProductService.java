package com.example.SpringMVCThymeleafCRUD.service;


import com.example.SpringMVCThymeleafCRUD.dto.ProductDto;
import com.example.SpringMVCThymeleafCRUD.model.Product;
import com.example.SpringMVCThymeleafCRUD.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll(); // Returns raw list
    }

    public Product saveProduct(ProductDto productDto) {
        Product product = Product.builder()
                .id(productDto.getId())
                .name(productDto.getName())
                .category(productDto.getCategory())
                .price(productDto.getPrice())
                .build();

        return productRepository.save(product); // Returns saved Entity entity
    }

    public List<Product> getProductsByCategory(String cName) {
        return productRepository.findByCategory(cName);
    }

    public boolean existsByName(String name) {
        return productRepository.existsByName(name);

    }
}
