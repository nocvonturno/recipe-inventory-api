package com.recipe.service;

import com.recipe.model.UserInventory;
import com.recipe.repository.UserInventoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserInventoryService {
    @Autowired
    private UserInventoryRepository userInventoryRepository;

    public List<UserInventory> getAllUserInventories() {
        return userInventoryRepository.findAll();
    }

    public UserInventory getUserInventoryById(UUID id) {
        return userInventoryRepository.findById(id).orElse(null);
    }

    public UserInventory createUserInventory(UserInventory userInventory) {
        return userInventoryRepository.save(userInventory);
    }

    public UserInventory updateUserInventory(UUID id, UserInventory userInventoryDetails) {
        UserInventory userInventory = userInventoryRepository.findById(id).orElse(null);
        if (userInventory != null) {
            // Update fields
            userInventory.setQuantity(userInventoryDetails.getQuantity());
            userInventory.setUnit(userInventoryDetails.getUnit());
            userInventory.setExpiryDate(userInventoryDetails.getExpiryDate());
            userInventory.setLocation(userInventoryDetails.getLocation());
            userInventory.setNotes(userInventoryDetails.getNotes());
            return userInventoryRepository.save(userInventory);
        }
        return null;
    }

    public void deleteUserInventory(UUID id) {
        userInventoryRepository.deleteById(id);
    }
}
