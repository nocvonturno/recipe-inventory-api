package com.recipe.service;

import com.recipe.model.GroceryList;
import com.recipe.model.GroceryListItem;
import com.recipe.model.Ingredient;
import com.recipe.repository.GroceryListItemsRepository;

import com.recipe.repository.IngredientsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.*;

@Service
public class GroceryListItemsService {
    @Autowired
    private GroceryListItemsRepository groceryListItemsRepository;

    @Autowired
    private IngredientsRepository ingredientsRepository;

    @Autowired
    private GroceryListService groceryListService;

    public Page<GroceryListItem> getAllGroceryListItemsByGroceryList(GroceryList GroceryList , Pageable pageable) {
        return groceryListItemsRepository.findAllByGroceryList( GroceryList,  pageable);
    }
    public List<GroceryListItem> getAllGroceryListItemsByGroceryList(GroceryList GroceryList) {
        return groceryListItemsRepository.findAllByGroceryList( GroceryList);
    }

    public GroceryListItem getGroceryListItemById(UUID id) {
        return groceryListItemsRepository.findById(id).orElse(null);
    }

    public GroceryListItem createGroceryListItem(GroceryListItem groceryListItem) {
        return groceryListItemsRepository.save(groceryListItem);
    }

    public GroceryListItem updateGroceryListItem(UUID id, GroceryListItem groceryListItemDetails) {
        GroceryListItem groceryListItem = groceryListItemsRepository.findById(id).orElse(null);
        if (groceryListItem != null) {
            // Update fields
            groceryListItem.setName(groceryListItemDetails.getName());
            groceryListItem.setQuantity(groceryListItemDetails.getQuantity());
            groceryListItem.setUnit(groceryListItemDetails.getUnit());
            groceryListItem.setChecked(groceryListItemDetails.isChecked());
            groceryListItem.setPriority(groceryListItemDetails.getPriority());
            groceryListItem.setNotes(groceryListItemDetails.getNotes());
            return groceryListItemsRepository.save(groceryListItem);
        }
        return null;
    }

    public void deleteGroceryListItem(UUID id) {
        groceryListItemsRepository.deleteById(id);
    }

    public List<GroceryListItem> createGroceryListItemsByGroceryList(UUID groceryListUUID ,List<GroceryListItem> groceryListItems) {
        GroceryList groceryList = groceryListService.getGroceryListById(groceryListUUID);
        List<GroceryListItem> returnList = new ArrayList<>();

        for(GroceryListItem  groceryListItem : groceryListItems) {
            returnList.add(createGroceryListItemByGroceryList(groceryList,groceryListItem));
        }

        return returnList;

    }

    public GroceryListItem createGroceryListItemByGroceryList(UUID groceryListUUID ,GroceryListItem groceryListItem) {
        GroceryList groceryList = groceryListService.getGroceryListById(groceryListUUID);
        return createGroceryListItemByGroceryList(groceryList,groceryListItem);
    }

    private GroceryListItem createGroceryListItemByGroceryList(GroceryList groceryList ,GroceryListItem groceryListItem) {


        if(groceryList!=null) {
            GroceryListItem duplicate = updatedDuplicate(groceryList,groceryListItem);
            if(duplicate == null ) {
                ZonedDateTime now = ZonedDateTime.now();
                groceryListItem.setGroceryList(groceryList);
                groceryListItem.setCreatedAt(now);
                groceryListItem.setPriority(groceryListItem.getPriority()!=null?groceryListItem.getPriority():999);
                Ingredient ingredient = ingredientsRepository.findById(groceryListItem.getIngredient().getId()).orElse(null);
                groceryListItem.setIngredient(ingredient);
                return groceryListItemsRepository.save(groceryListItem);
            } else {
                return duplicate;
            }
        }

        return null;

    }

    private GroceryListItem updatedDuplicate(GroceryList groceryList, GroceryListItem groceryListItem) {
        List<GroceryListItem> itemsInCurrentList = getAllGroceryListItemsByGroceryList(groceryList);
        for(GroceryListItem  item : itemsInCurrentList) {
            if(item.getIngredient().getId().equals(groceryListItem.getIngredient().getId())) {
                if(item.getUnit().equals(groceryListItem.getUnit())) {
                    item.setQuantity(item.getQuantity()+groceryListItem.getQuantity());
                    item.setUpdatedAt(ZonedDateTime.now());
                    return groceryListItemsRepository.save(item);
                }
            }
        }
        return null;
    }
}
