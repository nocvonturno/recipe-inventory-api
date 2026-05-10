package com.recipe.repository;

import com.recipe.model.UserInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserInventoryRepository extends JpaRepository<UserInventory, UUID> {
}
