package com.example.webbanhang0602.config;

import com.example.webbanhang0602.models.Category;
import com.example.webbanhang0602.models.Product;
import com.example.webbanhang0602.repository.CategoryRepository;
import com.example.webbanhang0602.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (categoryRepository.count() == 0) {
            // Create parent categories with icons
            Category electronics = new Category();
            electronics.setName("Điện tử");
            electronics.setIcon("fa-solid fa-laptop");
            categoryRepository.save(electronics);

            Category fashion = new Category();
            fashion.setName("Thời trang");
            fashion.setIcon("fa-solid fa-shirt");
            categoryRepository.save(fashion);

            Category home = new Category();
            home.setName("Gia dụng");
            home.setIcon("fa-solid fa-house");
            categoryRepository.save(home);

            // Create subcategories for electronics
            Category phones = new Category();
            phones.setName("Điện thoại");
            phones.setIcon("fa-solid fa-mobile");
            phones.setParent(electronics);
            categoryRepository.save(phones);

            Category laptops = new Category();
            laptops.setName("Laptop");
            laptops.setIcon("fa-solid fa-laptop");
            laptops.setParent(electronics);
            categoryRepository.save(laptops);

            Category accessories = new Category();
            accessories.setName("Phụ kiện");
            accessories.setIcon("fa-solid fa-keyboard");
            accessories.setParent(electronics);
            categoryRepository.save(accessories);

            // Create products with discounts
            Product laptop = new Product();
            laptop.setName("Laptop Dell XPS 13");
            laptop.setPrice(25000000);
            laptop.setDescription("Laptop cao cấp, hiệu năng mạnh mẽ");
            laptop.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            laptop.setCategory(laptops); // Use subcategory
            laptop.setHasDiscount(true);
            laptop.setDiscountPercentage(15.0);
            productRepository.save(laptop);

            Product phone = new Product();
            phone.setName("iPhone 14 Pro");
            phone.setPrice(28000000);
            phone.setDescription("Smartphone cao cấp từ Apple");
            phone.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            phone.setCategory(phones); // Use subcategory
            phone.setHasDiscount(true);
            phone.setDiscountPercentage(10.0);
            productRepository.save(phone);

            Product tshirt = new Product();
            tshirt.setName("Áo thun cao cấp");
            tshirt.setPrice(299000);
            tshirt.setDescription("Áo thun cotton 100%");
            tshirt.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            tshirt.setCategory(fashion);
            tshirt.setHasDiscount(false);
            tshirt.setDiscountPercentage(0.0);
            productRepository.save(tshirt);

            Product jeans = new Product();
            jeans.setName("Quần Jean Slim Fit");
            jeans.setPrice(599000);
            jeans.setDescription("Quần jean thời trang");
            jeans.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            jeans.setCategory(fashion);
            jeans.setHasDiscount(true);
            jeans.setDiscountPercentage(20.0);
            productRepository.save(jeans);

            Product blender = new Product();
            blender.setName("Máy xay sinh tố");
            blender.setPrice(1200000);
            blender.setDescription("Máy xay đa năng công suất cao");
            blender.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            blender.setCategory(home);
            blender.setHasDiscount(true);
            blender.setDiscountPercentage(25.0);
            productRepository.save(blender);

            Product vacuum = new Product();
            vacuum.setName("Máy hút bụi");
            vacuum.setPrice(2500000);
            vacuum.setDescription("Máy hút bụi không dây");
            vacuum.setImageUrl(null); // Người dùng sẽ tự upload ảnh
            vacuum.setCategory(home);
            vacuum.setHasDiscount(false);
            vacuum.setDiscountPercentage(0.0);
            productRepository.save(vacuum);

            System.out.println("✅ Sample data initialized successfully!");
        }
    }
}
