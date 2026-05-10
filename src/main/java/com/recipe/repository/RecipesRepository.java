package com.recipe.repository;

import com.recipe.model.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface RecipesRepository extends JpaRepository<Recipe, UUID> {

    @Query("SELECT a FROM Recipe a WHERE " +
            "LOWER(a.description) LIKE LOWER(CONCAT('%', :searchText, '%')) OR " +
            "LOWER(a.title) LIKE LOWER(CONCAT('%', :searchText, '%')) OR " +
            "LOWER(a.cuisineType) LIKE LOWER(CONCAT('%', :searchText, '%'))")
    Page<Recipe> findRecipesBySearchText(@Param("searchText") String searchText, Pageable pageable);

        @Query("SELECT DISTINCT i.cuisineType FROM Recipe i WHERE i.cuisineType IS NOT NULL " +
           "AND LOWER(i.cuisineType) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<String> findCuisineTypesByQuery(String query);
}
