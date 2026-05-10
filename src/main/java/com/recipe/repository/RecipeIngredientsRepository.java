package com.recipe.repository;

import com.recipe.model.RecipeIngredients;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface RecipeIngredientsRepository extends JpaRepository<RecipeIngredients, UUID> {
    List<RecipeIngredients> findByRecipeId(UUID recipeId);
}
