package com.virtualfitting.model;

import javafx.beans.property.*;
import java.time.LocalDate;
import java.util.Map;

public class WardrobeStats {
    private final IntegerProperty totalItems = new SimpleIntegerProperty(0);
    private final DoubleProperty totalValue = new SimpleDoubleProperty(0.0);
    private final IntegerProperty favoriteItems = new SimpleIntegerProperty(0);
    private final IntegerProperty itemsWithFittings = new SimpleIntegerProperty(0);
    private final ObjectProperty<LocalDate> lastAddedItemDate = new SimpleObjectProperty<>();
    private final DoubleProperty averageItemPrice = new SimpleDoubleProperty(0.0);
    private final IntegerProperty itemsAddedThisMonth = new SimpleIntegerProperty(0);

    // Конструктор
    public WardrobeStats() {}

    // Геттеры и сеттеры
    public int getTotalItems() { return totalItems.get(); }
    public void setTotalItems(int count) { this.totalItems.set(count); }
    public IntegerProperty totalItemsProperty() { return totalItems; }

    public double getTotalValue() { return totalValue.get(); }
    public void setTotalValue(double value) { this.totalValue.set(value); }
    public DoubleProperty totalValueProperty() { return totalValue; }

    public int getFavoriteItems() { return favoriteItems.get(); }
    public void setFavoriteItems(int count) { this.favoriteItems.set(count); }
    public IntegerProperty favoriteItemsProperty() { return favoriteItems; }

    public int getItemsWithFittings() { return itemsWithFittings.get(); }
    public void setItemsWithFittings(int count) { this.itemsWithFittings.set(count); }
    public IntegerProperty itemsWithFittingsProperty() { return itemsWithFittings; }

    public LocalDate getLastAddedItemDate() { return lastAddedItemDate.get(); }
    public void setLastAddedItemDate(LocalDate date) { this.lastAddedItemDate.set(date); }
    public ObjectProperty<LocalDate> lastAddedItemDateProperty() { return lastAddedItemDate; }

    public double getAverageItemPrice() { return averageItemPrice.get(); }
    public void setAverageItemPrice(double price) { this.averageItemPrice.set(price); }
    public DoubleProperty averageItemPriceProperty() { return averageItemPrice; }

    public int getItemsAddedThisMonth() { return itemsAddedThisMonth.get(); }
    public void setItemsAddedThisMonth(int count) { this.itemsAddedThisMonth.set(count); }
    public IntegerProperty itemsAddedThisMonthProperty() { return itemsAddedThisMonth; }

    // Методы для обновления статистики
    public void updateFromMap(Map<String, Object> statsMap) {
        if (statsMap.containsKey("totalItems")) {
            totalItems.set((Integer) statsMap.get("totalItems"));
        }
        if (statsMap.containsKey("totalValue")) {
            totalValue.set((Double) statsMap.get("totalValue"));
        }
        if (statsMap.containsKey("favoriteItems")) {
            favoriteItems.set((Integer) statsMap.get("favoriteItems"));
        }
        if (statsMap.containsKey("itemsWithFittings")) {
            itemsWithFittings.set((Integer) statsMap.get("itemsWithFittings"));
        }
        if (statsMap.containsKey("lastAddedItemDate")) {
            lastAddedItemDate.set((LocalDate) statsMap.get("lastAddedItemDate"));
        }
        if (statsMap.containsKey("averageItemPrice")) {
            averageItemPrice.set((Double) statsMap.get("averageItemPrice"));
        }
        if (statsMap.containsKey("itemsAddedThisMonth")) {
            itemsAddedThisMonth.set((Integer) statsMap.get("itemsAddedThisMonth"));
        }
    }

    @Override
    public String toString() {
        return String.format("Статистика: %d вещей на сумму %.2f руб.",
                totalItems.get(), totalValue.get());
    }
}