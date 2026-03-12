package com.example.webbanhang0602.controller;

import com.example.webbanhang0602.service.CartService;
import com.example.webbanhang0602.service.CategoryService;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class CartController
{
    @Autowired
    CartService cartService;

    @Autowired
    CategoryService categoryService;

    @GetMapping
    public String showCart(Model model)
    {
        model.addAttribute("cartItems", cartService.getCartItems());
        // Thêm menu category
        model.addAttribute("rootCategories", categoryService.getRootCategories());
        model.addAttribute("selectedCategoryId", null);
        // Thêm cartCount cho badge
        var cartItems = cartService.getCartItems();
        int cartCount = cartItems.stream().mapToInt(item -> item.getQuantity()).sum();
        model.addAttribute("cartCount", cartCount);
        return "/cart/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, @RequestParam(required = false) Integer quantity)
    {
        int qty = (quantity == null) ? 1 : quantity;
        cartService.addToCart(productId, qty);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId)
    {
        cartService.removeFromCart(productId);
        return "redirect:/cart";
    }
    @GetMapping("/clear")
    public String clearCart()
    {
        cartService.clearCart();
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long productId, @RequestParam Integer quantity) {
        cartService.updateQuantity(productId, quantity);
        return "redirect:/cart";
    }
}
