package com.recipe.repository;

import com.recipe.model.GroceryList;
import com.recipe.model.GroceryListItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GroceryListItemsRepository extends JpaRepository<GroceryListItem, UUID> {

    Page<GroceryListItem> findAllByGroceryList(GroceryList GroceryList, Pageable pageable);
    List<GroceryListItem> findAllByGroceryList(GroceryList GroceryList);
}
