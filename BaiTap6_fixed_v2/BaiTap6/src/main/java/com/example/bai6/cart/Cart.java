package com.example.bai6.cart;

import lombok.Data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Data
public class Cart {
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public void addItem(CartItem item, int quantityToAdd) {
        CartItem existing = items.get(item.getProductId());
        if (existing == null) {
            item.setQuantity(Math.max(1, quantityToAdd));
            items.put(item.getProductId(), item);
            return;
        }
        existing.setQuantity(existing.getQuantity() + Math.max(1, quantityToAdd));
    }

    public void updateQuantity(Long productId, int quantity) {
        if (!items.containsKey(productId)) {
            return;
        }
        if (quantity <= 0) {
            items.remove(productId);
            return;
        }
        items.get(productId).setQuantity(quantity);
    }

    public void removeItem(Long productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }

    public List<CartItem> getItemList() {
        return new ArrayList<>(items.values());
    }

    public int getTotalQuantity() {
        return items.values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public long getTotalAmount() {
        return items.values().stream().mapToLong(CartItem::getLineTotal).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
