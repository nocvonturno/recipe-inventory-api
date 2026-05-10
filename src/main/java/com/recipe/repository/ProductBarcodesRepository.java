package com.recipe.repository;

import com.recipe.model.ProductBarcodes;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ProductBarcodesRepository extends JpaRepository<ProductBarcodes, UUID> {
}
