package com.example.SpringMVCThymeleafCRUD.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductDto {

        private Integer id;
        @NotBlank(message = "Product name is required")
        private String name;
        @NotBlank(message = "Category is required")
        private String category;
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        private Double price;
}
