package com.recipe.service;

import com.recipe.model.GroceryList;
import com.recipe.model.Users;
import com.recipe.repository.GroceryListsRepository;

import com.recipe.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class GroceryListService {
    @Autowired
    private GroceryListsRepository groceryListsRepository;
    @Autowired
    private UsersRepository usersRepository;


    public Page<GroceryList> getAllGroceryLists(Pageable pageable) {
        return groceryListsRepository.findAll(pageable);
    }

    public GroceryList getGroceryListById(UUID id) {
        return groceryListsRepository.findById(id).orElse(null);
    }

    public GroceryList createGroceryList(GroceryList groceryList) {
        ZonedDateTime now = ZonedDateTime.now();
        if (groceryList.getUser()!=null && groceryList.getUser().getId()!=null)   {
            Users user = usersRepository.findById(groceryList.getUser().getId()).get();
            groceryList.setUser(user);
        } else {
            Users user = usersRepository.findById(UUID.fromString("5117e8b4-b709-450b-b8e7-6836e22ba017")).get();
            groceryList.setUser(user);
        }
        groceryList.setCreatedAt(now);
        return groceryListsRepository.save(groceryList);
    }

    public GroceryList updateGroceryList(UUID id, GroceryList groceryListDetails) {
        GroceryList groceryList = groceryListsRepository.findById(id).orElse(null);
        if (groceryList != null) {
            // Update fields
            ZonedDateTime now = ZonedDateTime.now();
            groceryList.setName(groceryListDetails.getName());
            groceryList.setDescription(groceryListDetails.getDescription());
            groceryList.setActive(groceryListDetails.isActive());
            groceryList.setUpdatedAt(now);
            return groceryListsRepository.save(groceryList);
        }
        return null;
    }

    public void deleteGroceryList(UUID id) {
        groceryListsRepository.deleteById(id);
    }

    public Page<GroceryList> searchGroceryLists(String searchText, Pageable pageable) {
        return groceryListsRepository.findGroceryListsBySearchText(searchText,pageable);
    }

}
