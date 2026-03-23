package com.example.bai6.model;

import lombok.Data;

@Data
public class OrderDetail {
    private Long id;
    private Product product;
    private Integer quantity;
    private Long price;
    private Long lineTotal;
}
