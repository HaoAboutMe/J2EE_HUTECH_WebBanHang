package com.example.webbanhang0602.repository;

import com.example.webbanhang0602.models.Category;
import com.example.webbanhang0602.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>
{
}
