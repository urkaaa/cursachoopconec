package com.virtualfitting.view.components;

import com.virtualfitting.model.ClothingItem;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ClothingDetailsDialog extends Dialog<Void> {

    public ClothingDetailsDialog(ClothingItem item,
                                 Runnable onEditClick,
                                 Runnable onAddFittingClick) {
        setTitle("Детали: " + item.getName());

        VBox content = new VBox(15);
        content.setPadding(new javafx.geometry.Insets(20));

        Label titleLabel = new Label(item.getName());
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        GridPane infoGrid = createInfoGrid(item);

        HBox buttonBox = createButtonBox(onEditClick, onAddFittingClick);

        content.getChildren().addAll(titleLabel, infoGrid, buttonBox);
        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private GridPane createInfoGrid(ClothingItem item) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(5);

        int row = 0;
        grid.add(new Label("Категория:"), 0, row);
        grid.add(new Label(item.getCategory()), 1, row++);

        grid.add(new Label("Размер:"), 0, row);
        grid.add(new Label(item.getSize()), 1, row++);

        grid.add(new Label("Цвет:"), 0, row);
        grid.add(new Label(item.getColor()), 1, row++);

        grid.add(new Label("Бренд:"), 0, row);
        grid.add(new Label(item.getBrand()), 1, row++);

        grid.add(new Label("Цена:"), 0, row);
        grid.add(new Label(String.format("%.2f руб.", item.getPrice())), 1, row++);

        grid.add(new Label("Дата покупки:"), 0, row);
        grid.add(new Label(item.getPurchaseDate().toString()), 1, row++);

        grid.add(new Label("Избранное:"), 0, row);
        grid.add(new Label(item.isFavorite() ? "Да ★" : "Нет"), 1, row++);

        if (item.getDescription() != null && !item.getDescription().isEmpty()) {
            grid.add(new Label("Описание:"), 0, row);
            TextArea descArea = new TextArea(item.getDescription());
            descArea.setEditable(false);
            descArea.setWrapText(true);
            descArea.setPrefRowCount(4);
            grid.add(descArea, 1, row);
        }

        return grid;
    }

    private HBox createButtonBox(Runnable onEditClick, Runnable onAddFittingClick) {
        HBox box = new HBox(10);

        Button editButton = new Button("✏️ Редактировать");
        editButton.setOnAction(e -> {
            close();
            onEditClick.run();
        });

        Button addFittingButton = new Button("👗 Добавить примерку");
        addFittingButton.setOnAction(e -> {
            close();
            onAddFittingClick.run();
        });

        box.getChildren().addAll(editButton, addFittingButton);
        return box;
    }
}