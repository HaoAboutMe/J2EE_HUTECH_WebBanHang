package com.example.webbanhang0602.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;
    double price;
    String description;

    String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    Category category;

    // Discount fields
    boolean hasDiscount = false;
    double discountPercentage = 0.0;

    // Calculate discounted price
    public double getDiscountedPrice() {
        if (hasDiscount && discountPercentage > 0) {
            return price - (price * discountPercentage / 100);
        }
        return price;
    }

    // Calculate savings amount
    public double getSavingsAmount() {
        if (hasDiscount && discountPercentage > 0) {
            return price * discountPercentage / 100;
        }
        return 0.0;
    }
}
