package com.virtualfitting.analytics;

import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.service.FittingService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ClothingEfficiencyAnalyzer {
    private final ClothingService clothingService;
    private final FittingService fittingService;

    public ClothingEfficiencyAnalyzer(ClothingService clothingService, FittingService fittingService) {
        this.clothingService = clothingService;
        this.fittingService = fittingService;
    }

    public Map<String, Double> analyzeWardrobeEfficiency() {
        Map<String, Double> efficiencyScores = new HashMap<>();
        List<ClothingItem> items = clothingService.getAllClothing();

        final double PRICE_USAGE_WEIGHT = 0.30;
        final double RATING_WEIGHT = 0.25;
        final double VERSATILITY_WEIGHT = 0.25;
        final double AGE_WEIGHT = 0.20;

        double totalEfficiency = 0;

        for (ClothingItem item : items) {
            double efficiency = 0;

            // 1. Цена vs использование
            double priceScore = Math.max(0, 1.0 - (item.getPrice() / 20000.0));
            int usageCount = fittingService.getTotalFittingsForClothing(item.getName());
            double usageScore = Math.min(usageCount / 20.0, 1.0);
            efficiency += (priceScore * 0.4 + usageScore * 0.6) * PRICE_USAGE_WEIGHT;

            // 2. Средняя оценка
            double avgRating = fittingService.getAverageRatingForClothing(item.getName());
            double ratingScore = avgRating / 5.0;
            efficiency += ratingScore * RATING_WEIGHT;

            // 3. Универсальность (теги)
            int tagCount = item.getTags().size();
            double versatilityScore = Math.min(tagCount / 5.0, 1.0);
            efficiency += versatilityScore * VERSATILITY_WEIGHT;

            // 4. Возраст вещи
            long daysOwned = ChronoUnit.DAYS.between(item.getPurchaseDate(), LocalDate.now());
            double ageScore = Math.max(0, 1.0 - (daysOwned / 730.0));
            efficiency += ageScore * AGE_WEIGHT;

            double finalScore = Math.round(efficiency * 10000) / 100.0;
            efficiencyScores.put(item.getName(), finalScore);
            totalEfficiency += efficiency;
        }

        if (!items.isEmpty()) {
            double avgEfficiency = Math.round((totalEfficiency / items.size()) * 10000) / 100.0;
            efficiencyScores.put("Средняя эффективность гардероба", avgEfficiency);
        }

        return sortByValueDescending(efficiencyScores);
    }

    public List<String> getEfficiencyRecommendations() {
        Map<String, Double> scores = analyzeWardrobeEfficiency();
        List<String> recommendations = new ArrayList<>();

        List<Map.Entry<String, Double>> sorted = new ArrayList<>(scores.entrySet());
        sorted.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        if (sorted.size() > 3) {
            recommendations.add("⭐ Самые эффективные вещи:");
            for (int i = 0; i < Math.min(3, sorted.size()); i++) {
                if (!sorted.get(i).getKey().contains("гардероба")) {
                    recommendations.add("   • " + sorted.get(i).getKey() + " - " + sorted.get(i).getValue() + "%");
                }
            }

            recommendations.add("\n⚠️ Вещи с низкой эффективностью:");
            int count = 0;
            for (int i = sorted.size() - 1; i >= 0 && count < 3; i--) {
                if (!sorted.get(i).getKey().contains("гардероба") && sorted.get(i).getValue() < 50.0) {
                    recommendations.add("   • " + sorted.get(i).getKey() + " - " + sorted.get(i).getValue() + "%");
                    count++;
                }
            }
        }

        return recommendations;
    }

    private Map<String, Double> sortByValueDescending(Map<String, Double> map) {
        List<Map.Entry<String, Double>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        Map<String, Double> result = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : list) {
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }
}