package com.example.bai6.dto;

import com.example.bai6.model.Product;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProductPageResult {
    private List<Product> products;
    private int currentPage;
    private int totalPages;
    private boolean first;
    private boolean last;
}
