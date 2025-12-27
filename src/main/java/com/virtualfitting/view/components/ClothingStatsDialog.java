package com.virtualfitting.view.components;

import com.virtualfitting.controller.ClothingController;
import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.model.FittingSession;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;

public class ClothingStatsDialog extends Dialog<Void> {

    public ClothingStatsDialog(ClothingItem item, ClothingController controller) {
        setTitle("Статистика: " + item.getName());

        VBox content = new VBox(15);
        content.setPadding(new javafx.geometry.Insets(20));

        Label titleLabel = new Label(item.getName() + " (" + item.getCategory() + ")");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox statsBox = createStatsBox(item, controller);

        content.getChildren().addAll(titleLabel, statsBox);
        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private VBox createStatsBox(ClothingItem item, ClothingController controller) {
        VBox box = new VBox(10);

        int totalFittings = controller.getTotalFittingsForClothing(item.getName());
        double avgRating = controller.getAverageRatingForClothing(item.getName());

        box.getChildren().addAll(
                createStatLabel("📋 Всего примерок: " + totalFittings),
                createStatLabel("⭐ Средняя оценка: " + String.format("%.1f", avgRating))
        );

        if (totalFittings > 0) {
            Label historyLabel = new Label("📅 История примерок:");
            historyLabel.setStyle("-fx-font-weight: bold; -fx-padding: 10 0 0 0;");

            ListView<String> historyList = createHistoryList(item.getName(), controller);

            box.getChildren().addAll(historyLabel, historyList);
        } else {
            box.getChildren().add(new Label("ℹ️  Для этой одежды еще не было примерок"));
        }

        return box;
    }

    private ListView<String> createHistoryList(String clothingName, ClothingController controller) {
        ListView<String> listView = new ListView<>();
        List<FittingSession> fittings = controller.getFittingsForClothing(clothingName);

        for (FittingSession session : fittings) {
            String entry = String.format("%s - Оценка: %d/5 - %s",
                    session.getFormattedDate(),
                    session.getRating(),
                    session.getOccasion() != null ? session.getOccasion() : "Без указания"
            );
            listView.getItems().add(entry);
        }

        listView.setPrefHeight(150);
        return listView;
    }

    private Label createStatLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 14px;");
        return label;
    }
}