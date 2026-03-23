package com.example.bai6.model;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String name;
    private Long price;
    private String image;
    private Category category;
    private String description;
}
