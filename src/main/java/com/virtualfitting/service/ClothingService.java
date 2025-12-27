package com.virtualfitting.service;

import com.virtualfitting.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.*;
import java.util.stream.Collectors;

public class ClothingService {
    private final ObservableList<ClothingItem> clothingItems;
    private final ObservableList<ClothingItem> filteredItems;
    private final DataManager dataManager;

    // Новые коллекции
    private final ObservableList<Outfit> outfits = FXCollections.observableArrayList();
    private final ObservableList<ShoppingListItem> shoppingList = FXCollections.observableArrayList();
    private final ObservableList<Category> categories = FXCollections.observableArrayList();
    private final ObservableList<String> availableTags = FXCollections.observableArrayList();

    public ClothingService() {
        this.dataManager = new DataManager();
        this.clothingItems = dataManager.loadClothing();
        this.filteredItems = FXCollections.observableArrayList();

        // Загрузка дополнительных данных
        loadOutfits();
        loadShoppingList();
        loadCategories();
        loadAvailableTags();

        if (clothingItems.isEmpty()) {
            addTestData();
        }

        filteredItems.setAll(clothingItems);
    }

    private void loadOutfits() {
        // Упрощенная загрузка - в реальном приложении загружаем из DataManager
        if (outfits.isEmpty()) {
            // Тестовый комплект
            Outfit testOutfit = new Outfit("Офисный комплект");
            testOutfit.setDescription("Для работы в офисе");
            testOutfit.setOccasion("Работа");
            testOutfit.addClothingItem("Белая футболка");
            testOutfit.addClothingItem("Синие джинсы");
            outfits.add(testOutfit);
        }
    }

    private void loadShoppingList() {
        // Упрощенная загрузка
        if (shoppingList.isEmpty()) {
            ShoppingListItem item1 = new ShoppingListItem("Черные туфли", "Обувь");
            item1.setEstimatedPrice(3999.99);
            item1.setPriority(2);
            shoppingList.add(item1);

            ShoppingListItem item2 = new ShoppingListItem("Кожаная куртка", "Верхняя одежда");
            item2.setEstimatedPrice(12999.99);
            item2.setPriority(1);
            shoppingList.add(item2);
        }
    }

    private void loadCategories() {
        // Стандартные категории
        String[] categoryNames = {"Верхняя одежда", "Платья", "Брюки", "Юбки",
                "Футболки", "Рубашки", "Обувь", "Аксессуары", "Другое"};
        String[] icons = {"🧥", "👗", "👖", "👚", "👕", "👔", "👠", "🧣", "📦"};

        for (int i = 0; i < categoryNames.length; i++) {
            Category category = new Category(categoryNames[i]);
            category.setIcon(icons[i]);

            // Подсчет вещей в категории
            final int index = i; // нужно final или effectively final для использования в лямбде
            long count = clothingItems.stream()
                    .filter(item -> item.getCategory().equals(categoryNames[index]))
                    .count();

            category.setItemCount((int) count);
            categories.add(category);
        }
    }

    private void loadAvailableTags() {
        // Предопределенные теги
        String[] tags = {"Повседневное", "Офис", "Вечернее", "Спортивное",
                "Праздничное", "Уютное", "Стильное", "Классика",
                "Летнее", "Зимнее", "Домашнее", "Выходное"};
        availableTags.addAll(tags);
    }

    private void addTestData() {
        clothingItems.add(new ClothingItem("Черное платье", "Платья", "M", "Черный", "Zara", 2999.99));
        clothingItems.add(new ClothingItem("Синие джинсы", "Брюки", "42", "Синий", "Levi's", 4999.99));
        clothingItems.add(new ClothingItem("Белая футболка", "Футболки", "L", "Белый", "Nike", 1999.99));
        clothingItems.add(new ClothingItem("Красная куртка", "Верхняя одежда", "M", "Красный", "Columbia", 8999.99));
        clothingItems.add(new ClothingItem("Черные туфли", "Обувь", "39", "Черный", "Geox", 5999.99));

        // Добавляем теги тестовым данным
        clothingItems.get(0).setSeason(Season.WINTER);
        clothingItems.get(0).addTag("Вечернее");
        clothingItems.get(0).addTag("Праздничное");

        clothingItems.get(2).setSeason(Season.SUMMER);
        clothingItems.get(2).addTag("Спортивное");
        clothingItems.get(2).addTag("Повседневное");

        saveData();
    }

    // ========== Методы для одежды (существующие) ==========
    public ObservableList<ClothingItem> getAllClothing() {
        return filteredItems;
    }

    public ObservableList<ClothingItem> getOriginalClothing() {
        return clothingItems;
    }

    public void addClothing(ClothingItem item) {
        clothingItems.add(item);
        filteredItems.add(item);
        updateCategoryCount(item.getCategory(), 1);
        saveData();
    }

    public void updateClothing(ClothingItem oldItem, ClothingItem newItem) {
        int index = clothingItems.indexOf(oldItem);
        if (index != -1) {
            clothingItems.set(index, newItem);

            int filteredIndex = filteredItems.indexOf(oldItem);
            if (filteredIndex != -1) {
                filteredItems.set(filteredIndex, newItem);
            }
        }
        saveData();
    }

    public void deleteClothing(ClothingItem item) {
        clothingItems.remove(item);
        filteredItems.remove(item);
        updateCategoryCount(item.getCategory(), -1);
        saveData();
    }

    public void filterByCategory(String category) {
        if (category == null || category.isEmpty() || "Все категории".equals(category)) {
            filteredItems.setAll(clothingItems);
        } else {
            List<ClothingItem> filtered = clothingItems.stream()
                    .filter(item -> category.equals(item.getCategory()))
                    .collect(Collectors.toList());
            filteredItems.setAll(filtered);
        }
    }

    public void searchByName(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            filteredItems.setAll(clothingItems);
        } else {
            String searchLower = searchText.toLowerCase();
            List<ClothingItem> filtered = clothingItems.stream()
                    .filter(item -> item.getName().toLowerCase().contains(searchLower) ||
                            (item.getBrand() != null && item.getBrand().toLowerCase().contains(searchLower)))
                    .collect(Collectors.toList());
            filteredItems.setAll(filtered);
        }
    }

    public List<String> getAllCategories() {
        return clothingItems.stream()
                .map(ClothingItem::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    public Map<String, Long> getCategoryStatistics() {
        Map<String, Long> stats = new HashMap<>();
        for (ClothingItem item : clothingItems) {
            String category = item.getCategory();
            stats.put(category, stats.getOrDefault(category, 0L) + 1);
        }
        return stats;
    }

    public int getTotalItems() {
        return clothingItems.size();
    }

    public int getFavoriteCount() {
        return (int) clothingItems.stream()
                .filter(ClothingItem::isFavorite)
                .count();
    }

    // ========== Новые методы ==========

    // Для сезонов
    public List<Season> getAllSeasons() {
        return Arrays.asList(Season.values());
    }

    public Map<Season, Long> getSeasonStatistics() {
        return clothingItems.stream()
                .collect(Collectors.groupingBy(
                        ClothingItem::getSeason,
                        Collectors.counting()
                ));
    }

    // Для категорий (объектов)
    public ObservableList<Category> getCategories() {
        return categories;
    }

    private void updateCategoryCount(String categoryName, int delta) {
        for (Category category : categories) {
            if (category.getName().equals(categoryName)) {
                category.setItemCount(category.getItemCount() + delta);
                break;
            }
        }
    }

    // Для тегов
    public ObservableList<String> getAvailableTags() {
        return availableTags;
    }

    public Map<String, Long> getTagStatistics() {
        Map<String, Long> stats = new HashMap<>();
        for (ClothingItem item : clothingItems) {
            for (String tag : item.getTags()) {
                stats.put(tag, stats.getOrDefault(tag, 0L) + 1);
            }
        }
        return stats;
    }

    // Для комплектов
    public ObservableList<Outfit> getOutfits() {
        return outfits;
    }

    public void addOutfit(Outfit outfit) {
        outfits.add(outfit);
        saveOutfits();
    }

    public void deleteOutfit(Outfit outfit) {
        outfits.remove(outfit);
        saveOutfits();
    }

    // Для списка покупок
    public ObservableList<ShoppingListItem> getShoppingList() {
        return shoppingList;
    }

    public void addShoppingListItem(ShoppingListItem item) {
        shoppingList.add(item);
        saveShoppingList();
    }

    public void deleteShoppingListItem(ShoppingListItem item) {
        shoppingList.remove(item);
        saveShoppingList();
    }

    public void markShoppingItemPurchased(ShoppingListItem item, boolean purchased) {
        item.setPurchased(purchased);
        saveShoppingList();
    }

    // ========== Сохранение данных ==========
    private void saveData() {
        dataManager.saveClothing(clothingItems);
    }

    private void saveOutfits() {
        dataManager.saveOutfits(outfits);
    }

    private void saveShoppingList() {
        dataManager.saveShoppingList(shoppingList);
    }
}