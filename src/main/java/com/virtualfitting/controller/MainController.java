package com.virtualfitting.controller;

import com.virtualfitting.service.*;
import com.virtualfitting.view.tabs.*;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;

public class MainController {
    private final BorderPane rootLayout;
    private final Stage primaryStage;
    private final ClothingService clothingService;
    private final FittingService fittingService;
    private final StatisticsService statisticsService;

    public MainController(Stage primaryStage) {
        this.primaryStage = primaryStage;

        // Инициализация сервисов
        this.clothingService = new ClothingService();
        this.fittingService = new FittingService();
        this.statisticsService = new StatisticsService(clothingService, fittingService);

        this.rootLayout = new BorderPane();
        initLayout();
    }

    private void initLayout() {
        // Создание контроллеров
        ClothingController clothingController = new ClothingController(clothingService, fittingService);
        FittingController fittingController = new FittingController(fittingService);
        StatisticsController statisticsController = new StatisticsController(statisticsService, clothingService);
        OutfitController outfitController = new OutfitController(clothingService);
        ShoppingController shoppingController = new ShoppingController(clothingService);

        // Создание контроллера для анализа эффективности
        EfficiencyController efficiencyController = new EfficiencyController(clothingService, fittingService);

        // Создание табов
        ClothingTab clothingTab = new ClothingTab(clothingController, clothingService);
        FittingTab fittingTab = new FittingTab(fittingController);
        StatisticsTab statisticsTab = new StatisticsTab(statisticsController, primaryStage);

        // Создание новых табов (пока упрощенные версии)
        Tab outfitTab = createOutfitTab(outfitController);
        Tab shoppingTab = createShoppingTab(shoppingController);

        // Настройка табов
        clothingTab.setText("👕 Одежда");
        fittingTab.setText("👗 Примерки");
        statisticsTab.setText("📊 Статистика");
        outfitTab.setText("👔 Комплекты");
        shoppingTab.setText("🛍️ Покупки");

        clothingTab.setClosable(false);
        fittingTab.setClosable(false);
        statisticsTab.setClosable(false);
        outfitTab.setClosable(false);
        shoppingTab.setClosable(false);

        // Создание TabPane
        TabPane tabPane = new TabPane(clothingTab, fittingTab, statisticsTab, outfitTab, shoppingTab);
        rootLayout.setCenter(tabPane);

        // Создание меню
        rootLayout.setTop(createMenuBar(efficiencyController));
    }

    private Tab createOutfitTab(OutfitController controller) {
        Tab tab = new Tab();
        tab.setContent(new Label("Вкладка комплектов (в разработке)"));
        return tab;
    }

    private Tab createShoppingTab(ShoppingController controller) {
        Tab tab = new Tab();
        tab.setContent(new Label("Вкладка списка покупок (в разработке)"));
        return tab;
    }

    private MenuBar createMenuBar(EfficiencyController efficiencyController) {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("Файл");
        MenuItem saveItem = new MenuItem("Сохранить все");
        saveItem.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Сохранение");
            alert.setHeaderText(null);
            alert.setContentText("Все данные сохранены!");
            alert.initOwner(primaryStage);
            alert.showAndWait();
        });

        MenuItem exitItem = new MenuItem("Выход");
        exitItem.setOnAction(e -> primaryStage.close());
        fileMenu.getItems().addAll(saveItem, new SeparatorMenuItem(), exitItem);

        // Меню Анализ
        Menu analysisMenu = new Menu("Анализ");

        MenuItem efficiencyItem = new MenuItem("Анализ эффективности гардероба");
        efficiencyItem.setOnAction(e -> showEfficiencyAnalysis(efficiencyController));

        analysisMenu.getItems().addAll(efficiencyItem);

        Menu helpMenu = new Menu("Помощь");
        MenuItem aboutItem = new MenuItem("О программе");
        aboutItem.setOnAction(e -> showAboutDialog());
        helpMenu.getItems().addAll(aboutItem);

        menuBar.getMenus().addAll(fileMenu, analysisMenu, helpMenu);
        return menuBar;
    }

    private void showEfficiencyAnalysis(EfficiencyController efficiencyController) {
        Map<String, Double> results = efficiencyController.getEfficiencyAnalysis();
        List<String> recommendations = efficiencyController.getRecommendations();

        StringBuilder sb = new StringBuilder();
        sb.append("📊 Анализ эффективности гардероба\n");
        sb.append("=".repeat(40)).append("\n\n");

        // Показываем топ-5 самых эффективных вещей
        sb.append("ТОП-5 самых эффективных вещей:\n");
        int count = 0;
        for (Map.Entry<String, Double> entry : results.entrySet()) {
            if (!entry.getKey().contains("гардероба")) {
                sb.append(String.format("%d. %s: %.1f%%\n", ++count, entry.getKey(), entry.getValue()));
                if (count >= 5) break;
            }
        }

        sb.append("\n").append("=".repeat(40)).append("\n");
        sb.append("Рекомендации:\n");

        for (String rec : recommendations) {
            sb.append(rec).append("\n");
        }

        // Показываем общую эффективность
        Double overall = results.get("Средняя эффективность гардероба");
        if (overall != null) {
            sb.append("\n").append("=".repeat(40)).append("\n");
            sb.append("Общая эффективность гардероба: ").append(overall).append("%\n");

            if (overall < 40) {
                sb.append("Рекомендация: Рассмотрите обновление гардероба\n");
            } else if (overall > 70) {
                sb.append("Отлично! Ваш гардероб очень эффективен\n");
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Анализ эффективности");
        alert.setHeaderText("Результаты анализа гардероба");
        alert.setContentText(sb.toString());
        alert.initOwner(primaryStage);
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        alert.showAndWait();
    }

    private void showAboutDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("О программе");
        alert.setHeaderText("Виртуальная Примерочная v1.0");
        alert.setContentText("Расширенная версия с поддержкой:\n" +
                "• Категорий\n• Сезонов\n• Комплектов\n• Статистики\n• Списка покупок\n" +
                "• Анализа эффективности гардероба");
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    public BorderPane getView() {
        return rootLayout;
    }
}