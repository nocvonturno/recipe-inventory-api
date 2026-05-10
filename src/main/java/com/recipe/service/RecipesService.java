package com.recipe.service;

import com.recipe.model.*;
import com.recipe.repository.IngredientsRepository;
import com.recipe.repository.TagsRepository;
import com.recipe.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.recipe.repository.RecipesRepository;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecipesService {
    @Autowired
    private RecipesRepository recipesRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private IngredientsRepository ingredientsRepository;

    @Autowired
    private TagsRepository tagsRepository;

    public Page<Recipe> getAllRecipes(Pageable pageable) {
        return recipesRepository.findAll(pageable);
    }

    public Recipe getRecipeById(UUID id) {
        return recipesRepository.findById(id).orElse(null);
    }

    public Recipe createRecipe(Recipe recipe) {
        ZonedDateTime now = ZonedDateTime.now();
        if (recipe.getUser()!=null && recipe.getUser().getId()!=null)   {
            Users user = usersRepository.findById(recipe.getUser().getId()).get();
            recipe.setUser(user);
        }
        recipe.setCreatedAt(now);
        recipe.setDescription(recipe.getDescription().trim());
        recipe.setCuisineType(recipe.getCuisineType().trim());
        recipe.setTitle(recipe.getTitle().trim());
        recipe.getRecipeIngredients().stream().forEach(ri-> updateRecipeIngredients(now,ri));
        return recipesRepository.save(recipe);
    }

    private void updateRecipeIngredients(ZonedDateTime now, RecipeIngredients recipeIngredient) {
        recipeIngredient.setCreatedAt(now);
        Ingredient ingredients = ingredientsRepository.findById(recipeIngredient.getIngredient().getId()).orElse(null);
        recipeIngredient.setIngredient(ingredients);
    }
    public Recipe updateRecipe(UUID id, Recipe recipeDetails) {
        Recipe recipe = recipesRepository.findById(id).orElse(null);

        if (recipe != null) {
            ZonedDateTime now = ZonedDateTime.now();
            // Update fields
            recipe.setTitle(recipeDetails.getTitle());
            recipe.setDescription(recipeDetails.getDescription());
            recipe.setInstructions(recipeDetails.getInstructions());
            recipe.setPrepTimeMinutes(recipeDetails.getPrepTimeMinutes());
            recipe.setCookTimeMinutes(recipeDetails.getCookTimeMinutes());
            recipe.setServings(recipeDetails.getServings());
            recipe.setDifficultyLevel(recipeDetails.getDifficultyLevel());
            recipe.setCuisineType(recipeDetails.getCuisineType());
            recipe.setImageUrl(recipeDetails.getImageUrl());
            recipe.setPublic(recipeDetails.isPublic());
            recipe.setUpdatedAt(now);

            updateRecipeIngredients(recipe,recipeDetails,now);
            updateTags(recipe,recipeDetails);

            return recipesRepository.save(recipe);
        }
        return null;
    }

    private void updateTags(Recipe existing, Recipe updatedRecipe) {
        Map<UUID, Tag> existingTags = existing.getTags().stream().collect(Collectors.toMap(row -> row.getId(), row ->row));
        Map<UUID, Tag> newTags = updatedRecipe.getTags().stream().filter(row->row.getId()!=null).collect(Collectors.toMap(row -> row.getId(), row->row));

        for (UUID id : existingTags.keySet()) {
            if(newTags.get(id)==null) {
                existing.removeTag(existingTags.get(id));
            }
        }
        //add new recipeIngredients
        for (UUID id : newTags.keySet()) {
            if(existingTags.get(id)==null) {
                existing.addTag(tagsRepository.getById(id));
            }
        }
    }

    private void updateRecipeIngredients(Recipe existing, Recipe updatedRecipe,ZonedDateTime now) {
        Map<UUID, RecipeIngredients> existingRecipeIngredients = existing.getRecipeIngredients().stream().collect(Collectors.toMap(row -> row.getId(), row ->row));
        Map<UUID, RecipeIngredients> possibleUpdatedRecipeIngredients = updatedRecipe.getRecipeIngredients().stream().filter(row->row.getId()!=null).collect(Collectors.toMap(row -> row.getId(), row->row));
        List<RecipeIngredients> newRecipeIngredients =updatedRecipe.getRecipeIngredients().stream().filter(row->row.getId()==null).toList();
        //Delete removed ingredients
        for (UUID id : existingRecipeIngredients.keySet()) {
            if(possibleUpdatedRecipeIngredients.get(id)==null) {
                existing.removeRecipeIngredients(existingRecipeIngredients.get(id));
            }
        }

        //Update remaining ingredients
        for (UUID id : possibleUpdatedRecipeIngredients.keySet()) {
            RecipeIngredients current = existingRecipeIngredients.get(id);
            RecipeIngredients newValues = possibleUpdatedRecipeIngredients.get(id);
            current.setUnit(newValues.getUnit());
            current.setQuantity(newValues.getQuantity());
            current.setNotes(newValues.getNotes());
        }
        //add new recipeIngredients
        for(RecipeIngredients ri:newRecipeIngredients) {
            ri.setCreatedAt(now);
            existing.addRecipeIngredients(ri);
        }

    }

    public void deleteRecipe(UUID id) {
        recipesRepository.deleteById(id);
    }

    public Page<Recipe> searchRecipes(String searchText,Pageable pageable) {
        return recipesRepository.findRecipesBySearchText(searchText,pageable);
    }

        public List<String> getAutocompleteCuisineTypes(String query) {
        return recipesRepository.findCuisineTypesByQuery(query);
    }
}
