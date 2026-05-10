package com.recipe.controller;

import com.recipe.controller.view.PaginatedResponse;
import com.recipe.model.GroceryList;
import com.recipe.model.GroceryListItem;
import com.recipe.model.GroceryListItemsWrapper;
import com.recipe.service.GroceryListItemsService;
import com.recipe.service.GroceryListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://192.168.11.135:3001")
@RequestMapping("/grocerylist")
public class GroceryListController extends AbstractController {

    @Autowired
    private GroceryListService groceryListService;

    @Autowired
    private GroceryListItemsService groceryListItemsService;

    @GetMapping
    public PaginatedResponse<GroceryList> getAllGroceryLists(@PageableDefault(page = 0, size = 5, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(groceryListService.getAllGroceryLists(pageable));
    }

    @GetMapping("/{id}")
    public GroceryList getGroceryListById(@PathVariable UUID id) {
        return groceryListService.getGroceryListById(id);
    }

    @PostMapping
    public GroceryList createGroceryList(@RequestBody GroceryList groceryList) {
        return groceryListService.getGroceryListById(groceryListService.createGroceryList(groceryList).getId());
    }

    @DeleteMapping("/{id}")
    public void deleteGroceryList(@PathVariable UUID id) {
        groceryListService.deleteGroceryList(id);
    }

    @PutMapping("/{id}")
    public GroceryList updateRGroceryList(@PathVariable UUID id,@RequestBody GroceryList updateGroceryList) {
        groceryListService.updateGroceryList(id,updateGroceryList);
        return groceryListService.getGroceryListById(id);
    }

    @GetMapping("/search")
    public PaginatedResponse<GroceryList> searchGroceryListsByNameOrDescription(@RequestParam String searchText,@PageableDefault(page = 0, size = 5, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        return buildPaginatedResponse(groceryListService.searchGroceryLists(searchText,pageable));
    }


    //ITEMS
    @GetMapping("/{id}/grocerylistitems")
    public PaginatedResponse<GroceryListItem> getGroceryListById(@PathVariable UUID id, @PageableDefault(page = 0, size = 250, sort = "priority", direction = Sort.Direction.ASC) Pageable pageable) {

        return buildPaginatedResponse(groceryListItemsService.getAllGroceryListItemsByGroceryList(groceryListService.getGroceryListById(id),pageable));
    }

    @PostMapping("/{id}/grocerylistitem")
    public GroceryListItem createGroceryListItemByGroceryList(@PathVariable UUID id,@RequestBody GroceryListItem groceryListItem) {
        return groceryListItemsService.getGroceryListItemById(groceryListItemsService.createGroceryListItemByGroceryList(id,groceryListItem).getId());
    }

    @PostMapping("/{id}/grocerylistitems")
    public List<GroceryListItem> createGroceryListItemsByGroceryList(@PathVariable UUID id,@RequestBody GroceryListItemsWrapper groceryListItems) {
        return groceryListItemsService.createGroceryListItemsByGroceryList(id,groceryListItems.getGroceryListItems());
    }

    @DeleteMapping("/{id}/grocerylistitem/{itemid}")
    public void deleteGroceryList(@PathVariable UUID id,@PathVariable UUID itemid) {
        //TODO check if valid for this list
        groceryListItemsService.deleteGroceryListItem(itemid);
    }

}
