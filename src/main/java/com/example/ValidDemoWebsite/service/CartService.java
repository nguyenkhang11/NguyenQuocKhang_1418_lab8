package com.example.ValidDemoWebsite.service;

import com.example.ValidDemoWebsite.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CartService {

    @Autowired
    private ProductService productService;

    private static final String CART_SESSION_KEY = "cart";

    @SuppressWarnings("unchecked")
    public Map<Integer, Integer> getCart(HttpSession session) {
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, int productId, int quantity) {
        Map<Integer, Integer> cart = getCart(session);
        cart.put(productId, cart.getOrDefault(productId, 0) + quantity);
    }

    public void removeFromCart(HttpSession session, int productId) {
        Map<Integer, Integer> cart = getCart(session);
        cart.remove(productId);
    }

    public void updateQuantity(HttpSession session, int productId, int quantity) {
        Map<Integer, Integer> cart = getCart(session);
        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, quantity);
        }
    }

    public Map<Product, Integer> getCartItems(HttpSession session) {
        Map<Integer, Integer> cart = getCart(session);
        Map<Product, Integer> items = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product product = productService.get(entry.getKey());
            if (product != null) {
                items.put(product, entry.getValue());
            }
        }
        return items;
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }
}