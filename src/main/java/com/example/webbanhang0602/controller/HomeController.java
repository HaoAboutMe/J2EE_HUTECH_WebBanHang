package com.example.webbanhang0602.controller;

import com.example.webbanhang0602.models.Product;
import com.example.webbanhang0602.service.CartService;
import com.example.webbanhang0602.service.CategoryService;
import com.example.webbanhang0602.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final CartService cartService;

    @GetMapping("/")
    public String home(@RequestParam(required = false) Long categoryId, Model model) {
        List<Product> products;

        if (categoryId != null) {
            // Lọc sản phẩm theo danh mục
            products = productService.getAllProducts().stream()
                    .filter(p -> p.getCategory() != null && p.getCategory().getId().equals(categoryId))
                    .collect(Collectors.toList());
        } else {
            // Hiển thị tất cả sản phẩm
            products = productService.getAllProducts();
        }

        // Tách sản phẩm thành 2 nhóm: khuyến mãi và không khuyến mãi
        var promotionalProducts = products.stream()
                .filter(p -> p.isHasDiscount() && p.getDiscountPercentage() > 0)
                .collect(Collectors.toList());

        var regularProducts = products.stream()
                .filter(p -> !p.isHasDiscount() || p.getDiscountPercentage() == 0)
                .collect(Collectors.toList());

        model.addAttribute("products", products);
        model.addAttribute("promotionalProducts", promotionalProducts);
        model.addAttribute("regularProducts", regularProducts);
        model.addAttribute("rootCategories", categoryService.getRootCategories()); // Use root categories for menu
        model.addAttribute("selectedCategoryId", categoryId);
        // Thêm cartItems và cartCount cho badge
        var cartItems = cartService.getCartItems();
        model.addAttribute("cartItems", cartItems);
        int cartCount = cartItems.stream().mapToInt(item -> item.getQuantity()).sum();
        model.addAttribute("cartCount", cartCount);
        return "home/home";
    }

    // API mới: Hiển thị sản phẩm theo category ID với URL đẹp hơn
    @GetMapping("/{id}")
    public String homeByCategory(@PathVariable Long id, Model model) {
        // Lọc sản phẩm theo danh mục
        List<Product> products = productService.getAllProducts().stream()
                .filter(p -> p.getCategory() != null && p.getCategory().getId().equals(id))
                .collect(Collectors.toList());

        // Tách sản phẩm thành 2 nhóm: khuyến mãi và không khuyến mãi
        var promotionalProducts = products.stream()
                .filter(p -> p.isHasDiscount() && p.getDiscountPercentage() > 0)
                .collect(Collectors.toList());

        var regularProducts = products.stream()
                .filter(p -> !p.isHasDiscount() || p.getDiscountPercentage() == 0)
                .collect(Collectors.toList());

        // Lấy tên danh mục
        String categoryName = categoryService.getCategoryById(id)
                .map(c -> c.getName())
                .orElse("Danh mục");

        model.addAttribute("products", products);
        model.addAttribute("promotionalProducts", promotionalProducts);
        model.addAttribute("regularProducts", regularProducts);
        model.addAttribute("rootCategories", categoryService.getRootCategories()); // Use root categories for menu
        model.addAttribute("selectedCategoryId", id);
        model.addAttribute("selectedCategoryName", categoryName);
        return "home/home";
    }
}
