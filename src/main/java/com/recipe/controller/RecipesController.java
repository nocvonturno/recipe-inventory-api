package com.recipe.controller;

import com.recipe.controller.view.PaginatedResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import com.recipe.model.Recipe;
import com.recipe.service.RecipesService;

@RestController
@CrossOrigin(origins = "http://192.168.11.135:3001")
@RequestMapping("/recipes")
public class RecipesController extends AbstractController {

    @Autowired
    private RecipesService recipesService;

    @GetMapping
    public PaginatedResponse<Recipe> getAllRecipes(@PageableDefault(page = 0, size = 5, sort = "title", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(recipesService.getAllRecipes(pageable));
    }

    @GetMapping("/{id}")
    public Recipe getRecipeById(@PathVariable UUID id) {
        return recipesService.getRecipeById(id);
    }

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        return recipesService.getRecipeById(recipesService.createRecipe(recipe).getId());
    }

    @DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable UUID id) {
        recipesService.deleteRecipe(id);
    }

    @PutMapping("/{id}")
    public Recipe updateRecipe(@PathVariable UUID id,@RequestBody Recipe updateRecipe) {
        recipesService.updateRecipe(id,updateRecipe);
        return recipesService.getRecipeById(id);
    }

    //title,description,cuisinetype
    @GetMapping("/search")
    public PaginatedResponse<Recipe> searchRecipesByTitleDescriptionCuisinetype(@RequestParam String searchText,@PageableDefault(page = 0, size = 5, sort = "title", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(recipesService.searchRecipes(searchText,pageable));
    }

        @GetMapping("/autocomplete/cuisine")
    public List<String> autocompleteCuisineTypes(@RequestParam String query) {
        return recipesService.getAutocompleteCuisineTypes(query);
    }
}