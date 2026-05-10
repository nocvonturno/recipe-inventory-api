package com.recipe.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tags")
@Data
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    private String tag;

    @ToString.Exclude
    @JsonBackReference
    @ManyToMany(mappedBy = "tags")
    private Set<Recipe> recipes = new HashSet<>();

}
