package com.virtualfitting.controller;

import com.virtualfitting.model.Outfit;
import com.virtualfitting.service.ClothingService;
import javafx.collections.ObservableList;

public class OutfitController {
    private final ClothingService clothingService;

    public OutfitController(ClothingService clothingService) {
        this.clothingService = clothingService;
    }

    public ObservableList<Outfit> getOutfits() {
        return clothingService.getOutfits();
    }

    public void addOutfit(Outfit outfit) {
        clothingService.addOutfit(outfit);
    }

    public void deleteOutfit(Outfit outfit) {
        clothingService.deleteOutfit(outfit);
    }
}