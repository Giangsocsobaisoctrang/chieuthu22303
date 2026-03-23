package com.example.bai6.cart;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Long productId;
    private String productName;
    private String image;
    private Long price;
    private Integer quantity;
    private String categoryName;

    public Long getLineTotal() {
        return price * quantity;
    }
}
