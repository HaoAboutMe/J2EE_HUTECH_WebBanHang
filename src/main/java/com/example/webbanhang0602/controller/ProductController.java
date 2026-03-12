package com.example.webbanhang0602.controller;

import com.example.webbanhang0602.models.Product;
import com.example.webbanhang0602.service.CategoryService;
import com.example.webbanhang0602.service.FileStorageService;
import com.example.webbanhang0602.service.ProductService;
import com.example.webbanhang0602.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final FileStorageService fileStorageService;
    private final CartService cartService;

    // Hiển thị danh sách sản phẩm
    @GetMapping
    public String listProducts(Model model) {
        var allProducts = productService.getAllProducts();
        var promotionalProducts = allProducts.stream()
                .filter(p -> p.isHasDiscount() && p.getDiscountPercentage() > 0)
                .toList();
        var regularProducts = allProducts.stream()
                .filter(p -> !p.isHasDiscount() || p.getDiscountPercentage() == 0)
                .toList();

        model.addAttribute("promotionalProducts", promotionalProducts);
        model.addAttribute("regularProducts", regularProducts);
        model.addAttribute("products", allProducts);
        // Thêm cartCount cho badge
        var cartItems = cartService.getCartItems();
        int cartCount = cartItems.stream().mapToInt(item -> item.getQuantity()).sum();
        model.addAttribute("cartCount", cartCount);
        return "products/list";
    }

    // Hiển thị form thêm sản phẩm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "products/add";
    }

    // Xử lý thêm sản phẩm mới
    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product,
                           @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        // Handle image upload
        if (imageFile != null && !imageFile.isEmpty()) {
            String imagePath = fileStorageService.storeFile(imageFile);
            product.setImageUrl(imagePath);
        }

        productService.createProduct(product);
        return "redirect:/products";
    }

    // Hiển thị form sửa sản phẩm
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "products/edit";
    }

    // Xử lý cập nhật sản phẩm
    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable Long id,
                              @ModelAttribute Product product,
                              @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        // Get existing product to check old image
        Product existingProduct = productService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));

        // Handle image upload
        if (imageFile != null && !imageFile.isEmpty()) {
            // Delete old image if it exists and is a local file
            if (existingProduct.getImageUrl() != null && existingProduct.getImageUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(existingProduct.getImageUrl());
            }

            // Store new image
            String imagePath = fileStorageService.storeFile(imageFile);
            product.setImageUrl(imagePath);
        } else {
            // Keep old image if no new image uploaded
            product.setImageUrl(existingProduct.getImageUrl());
        }

        productService.updateProduct(id, product);
        return "redirect:/products";
    }

    // Xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        // Get product to delete its image
        productService.getProductById(id).ifPresent(product -> {
            // Delete image if it's a local file
            if (product.getImageUrl() != null && product.getImageUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(product.getImageUrl());
            }
        });

        productService.deleteProductById(id);
        return "redirect:/products";
    }

    // Xem chi tiết sản phẩm
    @GetMapping("/view/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        return "products/view";
    }
}

