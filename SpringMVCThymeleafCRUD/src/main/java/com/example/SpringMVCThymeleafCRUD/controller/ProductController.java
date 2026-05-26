package com.example.SpringMVCThymeleafCRUD.controller;

import com.example.SpringMVCThymeleafCRUD.dto.ProductDto;
import com.example.SpringMVCThymeleafCRUD.model.Product;
import com.example.SpringMVCThymeleafCRUD.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/")
    public String Home(Model model) {
        model.addAttribute("products", new ProductDto());
        return "index";
    }

    @GetMapping("/products")
    public String getAllProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "display-product";
    }

    @GetMapping("/products/add")
    public String addProductPage(Model model){

        model.addAttribute("product",
                new ProductDto());

        return "add-product";
    }


    @PostMapping("/products/save")
    public String saveProduct(@Valid @ModelAttribute("product") ProductDto productDto,
            BindingResult result,
            Model model) {

        if(result.hasErrors()){
            return "add-product";
        }

        // Duplicate Check
        if(productService.existsByName(productDto.getName())){
            model.addAttribute(
                    "duplicateError",
                    "Product already exists");
            return "add-product";
        }
        productService.saveProduct(productDto);

        return "redirect:/products";
    }

    /*@GetMapping("/products/category/{catagoryName}")
    ResponseEntity<List<Product>> getProductsByCategory(@PathVariable("categoryName") String cName) {
        List<Product> products = productService.getProductsByCategory(cName);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
        return ResponseEntity.ok(products); // Returns 200 OK
    }*/
}
