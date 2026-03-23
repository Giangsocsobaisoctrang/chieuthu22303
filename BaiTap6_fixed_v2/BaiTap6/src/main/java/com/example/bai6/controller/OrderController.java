package com.example.bai6.controller;

import com.example.bai6.cart.Cart;
import com.example.bai6.model.Order;
import com.example.bai6.service.CartService;
import com.example.bai6.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @GetMapping
    public String orderHistory(Authentication authentication, Model model) {
        model.addAttribute("orders", orderService.getOrdersByLoginName(authentication.getName()));
        return "order/list";
    }

    @PostMapping("/checkout")
    public String checkout(Authentication authentication,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        Cart cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Giỏ hàng đang trống, chưa thể đặt hàng.");
            return "redirect:/cart";
        }

        Order order = orderService.checkout(authentication.getName(), cart);
        cartService.clearCart(session);
        redirectAttributes.addFlashAttribute("successMessage", "Đặt hàng thành công. Mã đơn hàng: #" + order.getId());
        return "redirect:/orders";
    }
}
