package com.recipe.repository;

import com.recipe.model.Ingredient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface IngredientsRepository extends JpaRepository<Ingredient, UUID> {
    @Query("SELECT a FROM Ingredient a WHERE " +
            "LOWER(a.name) LIKE LOWER(CONCAT('%', :searchText, '%'))")
    Page<Ingredient> findIngredientsBySearchText(String searchText, Pageable pageable);
    
    @Query("SELECT DISTINCT i.category FROM Ingredient i WHERE i.category IS NOT NULL " +
           "AND LOWER(i.category) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<String> findCategoriesByQuery(String query);
}