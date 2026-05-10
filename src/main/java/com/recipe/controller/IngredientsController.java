package com.recipe.controller;

import com.recipe.controller.view.PaginatedResponse;
import com.recipe.model.Ingredient;
import com.recipe.service.IngredientsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://192.168.11.135:3001")
@RequestMapping("/ingredients")
public class IngredientsController extends AbstractController {

    @Autowired
    private IngredientsService ingredientsService;

    @GetMapping
    public PaginatedResponse<Ingredient> getAllRecipes(@PageableDefault(page = 0, size = 5, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(ingredientsService.getAllIngredients(pageable));
    }

    @GetMapping("/{id}")
    public Ingredient getIngredientById(@PathVariable UUID id) {
        return ingredientsService.getIngredientById(id);
    }

    @PostMapping
    public Ingredient createIngredient(@RequestBody Ingredient ingredient) {
        return ingredientsService.getIngredientById(ingredientsService.createIngredient(ingredient).getId());
    }

    @DeleteMapping("/{id}")
    public void deleteIngredient(@PathVariable UUID id) {
        ingredientsService.deleteIngredient(id);
    }

    @PutMapping("/{id}")
    public Ingredient updateIngredient(@PathVariable UUID id,@RequestBody Ingredient updateIngredient) {
        ingredientsService.updateIngredient(id,updateIngredient);
        return ingredientsService.getIngredientById(id);
    }

    @GetMapping("/search")
    public PaginatedResponse<Ingredient> searchIngredientsByName(@RequestParam String searchText, @PageableDefault(page = 0, size = 5, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(ingredientsService.searchIngredients(searchText,pageable));
    }
    
    @GetMapping("/autocomplete/categories")
    public List<String> autocompleteCategories(@RequestParam String query) {
        return ingredientsService.getAutocompleteCategories(query);
    }
}
