package com.example.SpringMVCThymeleafCRUD.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Struct;

@Entity
@Table(name = "Products")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "name", unique = true)
    private String name;
    @Column(name = "category")
    private String category;
    @Column(name = "price")
    private double price;
}
