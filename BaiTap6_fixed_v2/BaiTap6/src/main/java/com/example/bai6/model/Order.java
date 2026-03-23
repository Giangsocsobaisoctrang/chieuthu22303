package com.example.bai6.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Order {
    private Long id;
    private Account account;
    private LocalDateTime orderDate;
    private Long totalAmount;
    private List<OrderDetail> orderDetails = new ArrayList<>();
}
