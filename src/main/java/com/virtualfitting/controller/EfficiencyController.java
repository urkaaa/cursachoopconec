package com.virtualfitting.controller;

import com.virtualfitting.analytics.ClothingEfficiencyAnalyzer;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.service.FittingService;
import java.util.List;
import java.util.Map;

public class EfficiencyController {
    private final ClothingEfficiencyAnalyzer analyzer;

    public EfficiencyController(ClothingService clothingService, FittingService fittingService) {
        this.analyzer = new ClothingEfficiencyAnalyzer(clothingService, fittingService);
    }

    public Map<String, Double> getEfficiencyAnalysis() {
        return analyzer.analyzeWardrobeEfficiency();
    }

    public List<String> getRecommendations() {
        return analyzer.getEfficiencyRecommendations();
    }
}