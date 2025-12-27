package com.virtualfitting.controller;

import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.service.StatisticsService;
import javafx.collections.ListChangeListener;

import java.util.Map;

public class StatisticsController {
    private final StatisticsService statisticsService;
    private final ClothingService clothingService;
    private Map<String, Object> cachedStats;

    public StatisticsController(StatisticsService statisticsService, ClothingService clothingService) {
        this.statisticsService = statisticsService;
        this.clothingService = clothingService;
        this.cachedStats = statisticsService.getGeneralStatistics();

        // Слушаем изменения для обновления статистики
        setupListeners();
    }

    public Map<String, Object> getGeneralStatistics() {
        // Обновляем кэш
        cachedStats = statisticsService.getGeneralStatistics();
        return cachedStats;
    }

    public Map<String, Object> getClothingStatistics(ClothingItem clothing) {
        return statisticsService.getClothingStatistics(clothing);
    }

    public int getTotalClothingItems() {
        return clothingService.getTotalItems();
    }

    public int getFavoriteCount() {
        return clothingService.getFavoriteCount();
    }

    public void refreshStatistics() {
        cachedStats = statisticsService.getGeneralStatistics();
    }

    private void setupListeners() {
        // В реальном приложении здесь можно добавить слушателей изменений
        // в сервисах, чтобы автоматически обновлять статистику
    }
}