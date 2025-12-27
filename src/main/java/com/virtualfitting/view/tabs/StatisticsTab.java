package com.virtualfitting.view.tabs;

import com.virtualfitting.controller.StatisticsController;
import javafx.geometry.Insets;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Map;

public class StatisticsTab extends Tab {
    private final StatisticsController controller;
    private final Stage primaryStage;
    private VBox tabContent;
    private PieChart categoryChart;
    private GridPane statsGrid;

    public StatisticsTab(StatisticsController controller, Stage primaryStage) {
        this.controller = controller;
        this.primaryStage = primaryStage;
        initTab();
    }

    private void initTab() {
        tabContent = new VBox(20);
        tabContent.setPadding(new Insets(20));

        // Заголовок и кнопка обновления
        HBox headerBox = new HBox(10);
        headerBox.setPadding(new Insets(0, 0, 10, 0));

        Label titleLabel = new Label("📊 Общая статистика");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button refreshButton = new Button("🔄 Обновить");
        refreshButton.setOnAction(e -> refreshStatistics());

        headerBox.getChildren().addAll(titleLabel, refreshButton);

        // Получаем статистику
        Map<String, Object> stats = controller.getGeneralStatistics();

        // Сетка с основной статистикой
        statsGrid = createStatsGrid(stats);

        // Диаграмма категорий
        Label categoryTitle = new Label("📂 Распределение по категориям");
        categoryTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        categoryChart = createCategoryChart(stats);

        // Быстрые действия
        Label quickActionsTitle = new Label("⚡ Быстрые действия");
        quickActionsTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        HBox quickActionsBox = createQuickActionsBox();

        tabContent.getChildren().addAll(
                headerBox, statsGrid,
                new Separator(),
                categoryTitle, categoryChart,
                new Separator(),
                quickActionsTitle, quickActionsBox
        );

        this.setContent(tabContent);
    }

    private void refreshStatistics() {
        Map<String, Object> stats = controller.getGeneralStatistics();

        // Обновляем сетку статистики
        updateStatsGrid(stats);

        // Обновляем диаграмму
        updateCategoryChart(stats);
    }

    private GridPane createStatsGrid(Map<String, Object> stats) {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        updateStatsGridWithData(grid, stats);

        return grid;
    }

    private void updateStatsGrid(Map<String, Object> stats) {
        updateStatsGridWithData(statsGrid, stats);
    }

    private void updateStatsGridWithData(GridPane grid, Map<String, Object> stats) {
        grid.getChildren().clear();

        grid.add(createStatLabel("Всего вещей в гардеробе:"), 0, 0);
        grid.add(createValueLabel(stats.get("totalClothingItems").toString()), 1, 0);

        grid.add(createStatLabel("Всего примерок:"), 0, 1);
        grid.add(createValueLabel(stats.get("totalFittingSessions").toString()), 1, 1);

        grid.add(createStatLabel("Избранных вещей:"), 0, 2);
        grid.add(createValueLabel(stats.get("favoriteItemsCount").toString()), 1, 2);
    }

    private PieChart createCategoryChart(Map<String, Object> stats) {
        PieChart chart = new PieChart();
        updateCategoryChartWithData(chart, stats);
        chart.setTitle("Количество вещей по категориям");
        chart.setPrefHeight(300);

        return chart;
    }

    private void updateCategoryChart(Map<String, Object> stats) {
        updateCategoryChartWithData(categoryChart, stats);
    }

    private void updateCategoryChartWithData(PieChart chart, Map<String, Object> stats) {
        chart.getData().clear();

        if (stats.get("categoryStatistics") instanceof Map) {
            Map<?, ?> categoryStats = (Map<?, ?>) stats.get("categoryStatistics");
            categoryStats.forEach((cat, count) -> {
                PieChart.Data data = new PieChart.Data(
                        cat + " (" + count + ")",
                        ((Number) count).doubleValue()
                );
                chart.getData().add(data);
            });
        }
    }

    private HBox createQuickActionsBox() {
        HBox box = new HBox(10);

        Button addClothingBtn = new Button("➕ Добавить одежду");
        addClothingBtn.setOnAction(e -> showAddClothingDialog());

        Button viewAllBtn = new Button("👁️ Просмотреть все");
        viewAllBtn.setOnAction(e -> {
            showInfoAlert("Информация",
                    "Для просмотра всех вещей перейдите на вкладку 'Одежда'");
        });

        box.getChildren().addAll(addClothingBtn, viewAllBtn);
        return box;
    }

    private void showAddClothingDialog() {
        showInfoAlert("Информация",
                "Для добавления одежды перейдите на вкладку 'Одежда'");
    }

    private void showInfoAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.initOwner(primaryStage);
        alert.showAndWait();
    }

    private Label createStatLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 14px;");
        return label;
    }

    private Label createValueLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");
        return label;
    }
}