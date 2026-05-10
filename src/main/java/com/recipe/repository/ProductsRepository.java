package com.recipe.repository;

import com.recipe.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ProductsRepository extends JpaRepository<Products, UUID> {
}
