package com.recipe.service;

import com.recipe.model.Ingredient;
import com.recipe.repository.IngredientsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class IngredientsService {
    @Autowired
    private IngredientsRepository ingredientsRepository;

    public Page<Ingredient> getAllIngredients(Pageable pageable) {
        return ingredientsRepository.findAll(pageable);
    }

    public Ingredient getIngredientById(UUID id) {
        return ingredientsRepository.findById(id).orElse(null);
    }

    public Ingredient createIngredient(Ingredient ingredient) {
        ZonedDateTime now = ZonedDateTime.now();
        ingredient.setCreatedAt(now);
        ingredient.setName(ingredient.getName().trim());
        ingredient.setCategory(ingredient.getCategory().trim());
        ingredient.setDescription(ingredient.getDescription().trim());
        return ingredientsRepository.save(ingredient);
    }

    public Ingredient updateIngredient(UUID id, Ingredient ingredientDetails) {
        Ingredient ingredient = ingredientsRepository.findById(id).orElse(null);
        if (ingredient != null) {
            // Update fields
            ZonedDateTime now = ZonedDateTime.now();
            ingredient.setName(ingredientDetails.getName().trim());
            ingredient.setCategory(ingredientDetails.getCategory().trim());
            ingredient.setUnit(ingredientDetails.getUnit());
            ingredient.setDescription(ingredientDetails.getDescription().trim());

            ingredient.setUpdatedAt(now);
            return ingredientsRepository.save(ingredient);
        }
        return null;
    }

    public void deleteIngredient(UUID id) {
        //TODO check usage first
        ingredientsRepository.deleteById(id);
    }

    public Page<Ingredient> searchIngredients(String searchText, Pageable pageable) {
        return ingredientsRepository.findIngredientsBySearchText(searchText,pageable);
    }
    
    public List<String> getAutocompleteCategories(String query) {
        return ingredientsRepository.findCategoriesByQuery(query);
    }
}
