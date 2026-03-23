package com.example.bai6.service;

import com.example.bai6.cart.Cart;
import com.example.bai6.cart.CartItem;
import com.example.bai6.model.Account;
import com.example.bai6.model.Order;
import com.example.bai6.model.OrderDetail;
import com.example.bai6.model.Product;
import com.example.bai6.store.InMemoryStore;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private final InMemoryStore store;

    public OrderService(InMemoryStore store) {
        this.store = store;
    }

    public Order checkout(String loginName, Cart cart) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalStateException("Giỏ hàng đang trống.");
        }

        Account account = store.getAccountByLoginName(loginName);
        if (account == null) {
            throw new IllegalArgumentException("Không tìm thấy tài khoản đăng nhập.");
        }

        Order order = new Order();
        order.setAccount(account);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cart.getTotalAmount());

        for (CartItem cartItem : cart.getItemList()) {
            Product product = store.getProductById(cartItem.getProductId());
            if (product == null) {
                continue;
            }

            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setPrice(cartItem.getPrice());
            detail.setQuantity(cartItem.getQuantity());
            detail.setLineTotal(cartItem.getLineTotal());
            order.getOrderDetails().add(detail);
        }

        if (order.getOrderDetails().isEmpty()) {
            throw new IllegalStateException("Không còn sản phẩm hợp lệ để đặt hàng.");
        }

        return store.saveOrder(loginName, order);
    }

    public List<Order> getOrdersByLoginName(String loginName) {
        return store.getOrdersByLoginName(loginName);
    }
}
