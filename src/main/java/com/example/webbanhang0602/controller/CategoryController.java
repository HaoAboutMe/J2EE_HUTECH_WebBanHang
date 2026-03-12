package com.example.webbanhang0602.controller;

import com.example.webbanhang0602.models.Category;
import com.example.webbanhang0602.service.CategoryService;
import com.example.webbanhang0602.service.FileStorageService;
import com.example.webbanhang0602.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final FileStorageService fileStorageService;
    private final CartService cartService;

    // Hiển thị danh sách danh mục
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        // Thêm cartCount cho badge
        var cartItems = cartService.getCartItems();
        int cartCount = cartItems.stream().mapToInt(item -> item.getQuantity()).sum();
        model.addAttribute("cartCount", cartCount);
        return "categories/list";
    }

    // Hiển thị form thêm danh mục mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("allCategories", categoryService.getAllCategories());
        return "categories/add";
    }

    // Xử lý thêm danh mục mới
    @PostMapping("/add")
    public String addCategory(@ModelAttribute Category category,
                             @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        // Handle image upload if imageType is "image"
        if ("image".equals(category.getImageType()) && imageFile != null && !imageFile.isEmpty()) {
            String imagePath = fileStorageService.storeFile(imageFile);
            category.setImageUrl(imagePath);
            category.setIcon(null); // Clear icon if using image
        } else if ("icon".equals(category.getImageType())) {
            category.setImageUrl(null); // Clear imageUrl if using icon
        }

        categoryService.addCategory(category);
        return "redirect:/categories";
    }

    // Hiển thị form sửa danh mục
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
        model.addAttribute("category", category);
        model.addAttribute("allCategories", categoryService.getAllCategories());
        return "categories/edit";
    }

    // Xử lý cập nhật danh mục
    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable Long id,
                                @ModelAttribute Category category,
                                @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        // Get existing category
        Category existingCategory = categoryService.getCategoryById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));

        category.setId(id);

        // Handle image upload if imageType is "image"
        if ("image".equals(category.getImageType())) {
            if (imageFile != null && !imageFile.isEmpty()) {
                // Delete old image if exists
                if (existingCategory.getImageUrl() != null && existingCategory.getImageUrl().startsWith("/uploads/")) {
                    fileStorageService.deleteFile(existingCategory.getImageUrl());
                }
                // Upload new image
                String imagePath = fileStorageService.storeFile(imageFile);
                category.setImageUrl(imagePath);
            } else {
                // Keep old image if no new file uploaded
                category.setImageUrl(existingCategory.getImageUrl());
            }
            category.setIcon(null); // Clear icon if using image
        } else if ("icon".equals(category.getImageType())) {
            // Delete old image if switching from image to icon
            if (existingCategory.getImageUrl() != null && existingCategory.getImageUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(existingCategory.getImageUrl());
            }
            category.setImageUrl(null); // Clear imageUrl if using icon
        }

        categoryService.updateCategory(category);
        return "redirect:/categories";
    }

    // Xóa danh mục
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        // Delete image file if exists
        categoryService.getCategoryById(id).ifPresent(category -> {
            if (category.getImageUrl() != null && category.getImageUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(category.getImageUrl());
            }
        });

        categoryService.deleteCategoryById(id);
        return "redirect:/categories";
    }
}
