package com.example.bai6.service;

import com.example.bai6.cart.Cart;
import com.example.bai6.cart.CartItem;
import com.example.bai6.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    public static final String CART_SESSION_KEY = "SHOPPING_CART";

    public Cart getCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new Cart();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, Product product, int quantity) {
        Cart cart = getCart(session);
        cart.addItem(new CartItem(
                product.getId(),
                product.getName(),
                product.getImage(),
                product.getPrice(),
                quantity,
                product.getCategory() != null ? product.getCategory().getName() : "Không có danh mục"
        ), quantity);
    }

    public void updateQuantity(HttpSession session, Long productId, int quantity) {
        getCart(session).updateQuantity(productId, quantity);
    }

    public void removeFromCart(HttpSession session, Long productId) {
        getCart(session).removeItem(productId);
    }

    public void clearCart(HttpSession session) {
        getCart(session).clear();
    }
}
