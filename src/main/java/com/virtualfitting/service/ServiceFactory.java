package com.virtualfitting.service;

public class ServiceFactory {

    private static ClothingService clothingService;
    private static FittingService fittingService;
    private static StatisticsService statisticsService;

    public static ClothingService getClothingService() {
        if (clothingService == null) {
            clothingService = new ClothingService();
        }
        return clothingService;
    }

    public static FittingService getFittingService() {
        if (fittingService == null) {
            fittingService = new FittingService();
        }
        return fittingService;
    }

    public static StatisticsService getStatisticsService() {
        if (statisticsService == null) {
            statisticsService = new StatisticsService(getClothingService(), getFittingService());
        }
        return statisticsService;
    }
}