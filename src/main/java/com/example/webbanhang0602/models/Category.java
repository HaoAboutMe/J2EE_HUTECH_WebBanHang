package com.example.webbanhang0602.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class Category
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank(message = "Tên là bắt buộc")
    String name;

    // Image Type: "icon" or "image"
    String imageType = "icon"; // Default to icon

    // Icon class (Font Awesome) - used when imageType = "icon"
    String icon;

    // Image URL - used when imageType = "image"
    String imageUrl;

    // Parent Category (self-referencing)
    @ManyToOne
    @JoinColumn(name = "parent_id")
    Category parent;

    // Child Categories
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    List<Category> children = new ArrayList<>();

    // Helper method to check if category has children
    public boolean hasChildren() {
        return children != null && !children.isEmpty();
    }

    // Helper method to check if category is root (no parent)
    public boolean isRoot() {
        return parent == null;
    }
}
