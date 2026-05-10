package com.recipe.controller;

import com.recipe.controller.view.PaginatedResponse;
import com.recipe.model.Tag;
import com.recipe.service.TagsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://192.168.11.135:3001")
@RequestMapping("/tags")
public class TagsController extends AbstractController {

    @Autowired
    private TagsService tagsService;

    @GetMapping
    public PaginatedResponse<Tag> getAllRecipes(@PageableDefault(page = 0, size = 5, sort = "tag", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(tagsService.getAllTags(pageable));
    }

    @GetMapping("/{id}")
    public Tag getIngredientById(@PathVariable UUID id) {
        return tagsService.getTagById(id);
    }

    @PostMapping
    public Tag createIngredient(@RequestBody Tag tag) {
        return tagsService.getTagById(tagsService.createTag(tag).getId());
    }

    @DeleteMapping("/{id}")
    public void deleteIngredient(@PathVariable UUID id) {
        tagsService.deleteTag(id);
    }

    @PutMapping("/{id}")
    public Tag updateIngredient(@PathVariable UUID id,@RequestBody Tag updateTag) {
        tagsService.updateTag(id,updateTag);
        return tagsService.getTagById(id);
    }

}
