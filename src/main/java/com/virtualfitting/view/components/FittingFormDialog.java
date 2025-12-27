package com.virtualfitting.view.components;

import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.model.FittingSession;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.time.LocalDateTime;

public class FittingFormDialog extends Dialog<FittingSession> {

    public FittingFormDialog() {
        this(null);
    }

    public FittingFormDialog(ClothingItem preSelectedItem) {
        setTitle("Новая примерка");
        setHeaderText("Заполните информацию о примерке");

        ButtonType addButtonType = new ButtonType("Добавить", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        // Поле для названия одежды
        TextField clothingField = new TextField();
        clothingField.setPromptText("Название одежды");

        if (preSelectedItem != null) {
            clothingField.setText(preSelectedItem.getName());
            clothingField.setDisable(true); // Нельзя изменить если выбрана одежда
        }

        ComboBox<Integer> ratingCombo = new ComboBox<>();
        ratingCombo.getItems().addAll(1, 2, 3, 4, 5);
        ratingCombo.setValue(5);
        ratingCombo.setPromptText("Оценка");

        ComboBox<String> occasionCombo = new ComboBox<>();
        occasionCombo.getItems().addAll("Повседневное", "Работа", "Вечеринка",
                "Свидание", "Спорт", "Формальное", "Другое");
        occasionCombo.setPromptText("Случай");

        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Заметки о примерке...");
        notesArea.setPrefRowCount(3);

        int row = 0;
        grid.add(new Label("Одежда:"), 0, row);
        grid.add(clothingField, 1, row++);

        grid.add(new Label("Оценка (1-5):"), 0, row);
        grid.add(ratingCombo, 1, row++);

        grid.add(new Label("Случай:"), 0, row);
        grid.add(occasionCombo, 1, row++);

        grid.add(new Label("Заметки:"), 0, row);
        grid.add(notesArea, 1, row);

        getDialogPane().setContent(grid);

        setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    String clothingName = clothingField.getText();
                    if (clothingName == null || clothingName.trim().isEmpty()) {
                        AlertDialog.show("Ошибка", "Введите название одежды");
                        return null;
                    }

                    FittingSession fitting = new FittingSession(clothingName.trim());
                    fitting.setRating(ratingCombo.getValue());
                    fitting.setOccasion(occasionCombo.getValue());
                    fitting.setNotes(notesArea.getText());
                    fitting.setFittingDate(LocalDateTime.now());

                    return fitting;
                } catch (Exception e) {
                    AlertDialog.show("Ошибка", "Ошибка при создании примерки: " + e.getMessage());
                    return null;
                }
            }
            return null;
        });
    }
}