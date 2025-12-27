package com.virtualfitting.controller;

import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.model.FittingSession;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.service.FittingService;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.collections.ObservableList;

import java.util.List;

public class ClothingController {
    private final ClothingService clothingService;
    private final FittingService fittingService;

    public ClothingController(ClothingService clothingService, FittingService fittingService) {
        this.clothingService = clothingService;
        this.fittingService = fittingService;
    }

    // Методы для работы с одеждой
    public ObservableList<ClothingItem> getClothingData() {
        return clothingService.getAllClothing();
    }

    public void addClothing(ClothingItem item) {
        clothingService.addClothing(item);
    }

    public void updateClothing(ClothingItem oldItem, ClothingItem newItem) {
        clothingService.updateClothing(oldItem, newItem);
    }

    public void deleteClothing(ClothingItem item) {
        clothingService.deleteClothing(item);
    }

    public List<String> getAllCategories() {
        return clothingService.getAllCategories();
    }

    public void filterByCategory(String category) {
        clothingService.filterByCategory(category);
    }

    public void searchByName(String searchText) {
        clothingService.searchByName(searchText);
    }

    // Методы для работы с примерками
    public void addFitting(FittingSession fitting) {
        fittingService.addFitting(fitting);
    }

    public List<FittingSession> getFittingsForClothing(String clothingName) {
        return fittingService.getFittingsForClothing(clothingName);
    }

    public double getAverageRatingForClothing(String clothingName) {
        return fittingService.getAverageRatingForClothing(clothingName);
    }

    public int getTotalFittingsForClothing(String clothingName) {
        return fittingService.getTotalFittingsForClothing(clothingName);
    }

    public void showAlert(String title, String content) {
        AlertDialog.show(title, content);
    }
}