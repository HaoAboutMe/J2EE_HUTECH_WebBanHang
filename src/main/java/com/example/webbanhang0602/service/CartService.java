package com.example.webbanhang0602.service;

import com.example.webbanhang0602.models.CartItem;
import com.example.webbanhang0602.models.Product;
import com.example.webbanhang0602.repository.ProductRepository;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CartService
{
    List<CartItem> cartItems = new ArrayList<>();

    @Autowired
    ProductRepository productRepository;

    public void addToCart(Long productId, int quantity)
    {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));
        // Kiểm tra sản phẩm đã có trong giỏ chưa
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Nếu chưa có thì thêm mới
        cartItems.add(new CartItem(product, quantity));
    }

    public List<CartItem> getCartItems()
    {
        return cartItems;
    }

    public void removeFromCart(Long productId) {
        cartItems.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    public void clearCart() {
        cartItems.clear();
    }

    public void updateQuantity(Long productId, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                return;
            }
        }
    }
}
