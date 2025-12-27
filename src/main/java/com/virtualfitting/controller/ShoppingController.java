package com.virtualfitting.controller;

import com.virtualfitting.model.ShoppingListItem;
import com.virtualfitting.service.ClothingService;
import javafx.collections.ObservableList;

public class ShoppingController {
    private final ClothingService clothingService;

    public ShoppingController(ClothingService clothingService) {
        this.clothingService = clothingService;
    }

    public ObservableList<ShoppingListItem> getShoppingList() {
        return clothingService.getShoppingList();
    }

    public void addShoppingItem(ShoppingListItem item) {
        clothingService.addShoppingListItem(item);
    }

    public void deleteShoppingItem(ShoppingListItem item) {
        clothingService.deleteShoppingListItem(item);
    }

    public void markItemPurchased(ShoppingListItem item, boolean purchased) {
        clothingService.markShoppingItemPurchased(item, purchased);
    }
}