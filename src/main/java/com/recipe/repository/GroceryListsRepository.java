package com.recipe.repository;

import com.recipe.model.GroceryList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface GroceryListsRepository extends JpaRepository<GroceryList, UUID> {

    @Query("SELECT a FROM GroceryList a WHERE " +
            "LOWER(a.name) LIKE LOWER(CONCAT('%', :searchText, '%')) OR " +
            "LOWER(a.description) LIKE LOWER(CONCAT('%', :searchText, '%'))")
    Page<GroceryList> findGroceryListsBySearchText(String searchText, Pageable pageable);
}
