package com.recipe.service;

import com.recipe.model.RecipeIngredients;
import com.recipe.repository.RecipeIngredientsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RecipeIngredientsService {
    @Autowired
    private RecipeIngredientsRepository recipeIngredientsRepository;

    public List<RecipeIngredients> getAllRecipeIngredients() {
        return recipeIngredientsRepository.findAll();
    }

    public RecipeIngredients getRecipeIngredientById(UUID id) {
        return recipeIngredientsRepository.findById(id).orElse(null);
    }

    public RecipeIngredients createRecipeIngredient(RecipeIngredients recipeIngredient) {
        return recipeIngredientsRepository.save(recipeIngredient);
    }

    public RecipeIngredients updateRecipeIngredient(UUID id, RecipeIngredients recipeIngredientDetails) {
        RecipeIngredients recipeIngredient = recipeIngredientsRepository.findById(id).orElse(null);
        if (recipeIngredient != null) {
            // Update fields
            recipeIngredient.setQuantity(recipeIngredientDetails.getQuantity());
            recipeIngredient.setUnit(recipeIngredientDetails.getUnit());
            recipeIngredient.setNotes(recipeIngredientDetails.getNotes());
            return recipeIngredientsRepository.save(recipeIngredient);
        }
        return null;
    }

    public void deleteRecipeIngredient(UUID id) {
        recipeIngredientsRepository.deleteById(id);
    }

    // New method to get ingredients by recipe ID
    public List<RecipeIngredients> getIngredientsByRecipeId(UUID recipeId) {
        return recipeIngredientsRepository.findByRecipeId(recipeId);
    }
}
