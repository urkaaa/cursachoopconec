package com.virtualfitting.service;

import com.virtualfitting.model.*;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class StatisticsService {
    private final ClothingService clothingService;
    private final FittingService fittingService;

    public StatisticsService(ClothingService clothingService, FittingService fittingService) {
        this.clothingService = clothingService;
        this.fittingService = fittingService;
    }

    public Map<String, Object> getGeneralStatistics() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalClothingItems", clothingService.getTotalItems());
        stats.put("totalFittingSessions", fittingService.getTotalFittings());
        stats.put("favoriteItemsCount", clothingService.getFavoriteCount());

        Map<String, Long> categoryStats = clothingService.getCategoryStatistics();
        stats.put("categoryStatistics", categoryStats);

        if (!categoryStats.isEmpty()) {
            String mostPopularCategory = categoryStats.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("Нет данных");
            stats.put("mostPopularCategory", mostPopularCategory);
        }

        // Добавляем статистику по сезонам
        Map<Season, Long> seasonStats = clothingService.getSeasonStatistics();
        stats.put("seasonStatistics", seasonStats);

        // Добавляем статистику по тегам
        Map<String, Long> tagStats = clothingService.getTagStatistics();
        stats.put("tagStatistics", tagStats);

        // Статистика по комплектам
        stats.put("outfitsCount", clothingService.getOutfits().size());

        // Статистика по списку покупок
        long purchasedCount = clothingService.getShoppingList().stream()
                .filter(ShoppingListItem::isPurchased)
                .count();
        long pendingCount = clothingService.getShoppingList().size() - purchasedCount;
        stats.put("shoppingListPurchased", purchasedCount);
        stats.put("shoppingListPending", pendingCount);

        stats.put("recentFittings", fittingService.getRecentFittings(3));

        return stats;
    }

    public Map<String, Object> getClothingStatistics(ClothingItem clothing) {
        Map<String, Object> stats = new HashMap<>();

        stats.put("clothing", clothing);

        String clothingName = clothing.getName();
        int totalFittings = fittingService.getTotalFittingsForClothing(clothingName);
        double avgRating = fittingService.getAverageRatingForClothing(clothingName);

        stats.put("totalFittings", totalFittings);
        stats.put("averageRating", String.format("%.1f", avgRating));

        stats.put("fittingHistory", fittingService.getFittingsForClothing(clothingName));

        Map<String, Long> occasionStats = fittingService.getFittingsForClothing(clothingName).stream()
                .filter(f -> f.getOccasion() != null && !f.getOccasion().isEmpty())
                .collect(Collectors.groupingBy(FittingSession::getOccasion, Collectors.counting()));
        stats.put("occasionStatistics", occasionStats);

        // Информация о сезоне и тегах
        stats.put("season", clothing.getSeason().getFullName());
        stats.put("tags", clothing.getTags());

        return stats;
    }

    // Новый метод для получения расширенной статистики
    public Map<String, Object> getExtendedStatistics() {
        Map<String, Object> stats = getGeneralStatistics();

        // Расчет общей стоимости гардероба
        double totalValue = clothingService.getAllClothing().stream()
                .mapToDouble(ClothingItem::getPrice)
                .sum();
        stats.put("totalWardrobeValue", totalValue);

        // Расчет средней цены
        int itemCount = clothingService.getTotalItems();
        double averagePrice = itemCount > 0 ? totalValue / itemCount : 0;
        stats.put("averageItemPrice", String.format("%.2f", averagePrice));

        // Самые дорогие вещи
        String mostExpensive = clothingService.getAllClothing().stream()
                .max((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
                .map(ClothingItem::getName)
                .orElse("Нет данных");
        stats.put("mostExpensiveItem", mostExpensive);

        // Самые популярные теги (топ 5)
        Map<String, Long> tagStats = clothingService.getTagStatistics();
        String topTags = tagStats.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(5)
                .map(entry -> entry.getKey() + " (" + entry.getValue() + ")")
                .collect(Collectors.joining(", "));
        stats.put("topTags", topTags.isEmpty() ? "Нет данных" : topTags);

        return stats;
    }
}