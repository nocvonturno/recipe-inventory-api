package com.recipe.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.time.ZonedDateTime;
import java.util.*;

@Entity
@Table(name = "recipes")
@Data
public class Recipe { 
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users user;
    
    private String title;
    @Column(length = 5000)
    private String description;
    @Column(length = 5000)
    private String instructions;
    private Integer prepTimeMinutes;
    private Integer cookTimeMinutes;
    private Integer servings;
    private String difficultyLevel;
    private String cuisineType;


    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "recipe_tags",
            joinColumns = @JoinColumn(name = "recipe_id",
            referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id",
            referencedColumnName = "id"))
    private List<Tag> tags = new ArrayList<>();;

    private String imageUrl;
    private boolean isPublic;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<RecipeIngredients> recipeIngredients = new ArrayList<>();

    public void removeRecipeIngredients(RecipeIngredients recipeIngredients) {
        this.recipeIngredients.remove(recipeIngredients);
    }

    public void addRecipeIngredients(RecipeIngredients recipeIngredients) {
        this.recipeIngredients.add(recipeIngredients);
    }

    public void removeTag(Tag tag) {
        this.tags.remove(tag);
    }

    public void addTag(Tag tag) {
        this.tags.add(tag);
    }
}
