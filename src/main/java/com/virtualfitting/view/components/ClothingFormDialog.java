package com.virtualfitting.view.components;

import com.virtualfitting.model.*;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import java.time.LocalDate;
import java.util.List;

public class ClothingFormDialog extends Dialog<ClothingItem> {
    private ClothingService clothingService;

    public ClothingFormDialog() {
        this(null, null);
    }

    public ClothingFormDialog(ClothingItem existingItem, ClothingService clothingService) {
        this.clothingService = clothingService;

        setTitle(existingItem == null ? "Добавить новую одежду" : "Редактировать одежду");
        setHeaderText(existingItem == null ? "Заполните информацию об одежде" :
                "Редактирование: " + existingItem.getName());

        initDialog(existingItem);
    }

    private void initDialog(ClothingItem existingItem) {
        ButtonType saveButtonType = new ButtonType(
                existingItem == null ? "Добавить" : "Сохранить",
                ButtonBar.ButtonData.OK_DONE
        );
        getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        // Поля формы
        TextField nameField = new TextField();
        nameField.setPromptText("Название");

        ComboBox<String> categoryCombo = new ComboBox<>();
        categoryCombo.getItems().addAll("Верхняя одежда", "Платья", "Брюки", "Юбки",
                "Футболки", "Рубашки", "Обувь", "Аксессуары", "Другое");
        categoryCombo.setPromptText("Категория");

        TextField sizeField = new TextField();
        sizeField.setPromptText("Размер (M, L, 42, etc.)");

        TextField colorField = new TextField();
        colorField.setPromptText("Цвет");

        TextField brandField = new TextField();
        brandField.setPromptText("Бренд");

        TextField priceField = new TextField();
        priceField.setPromptText("Цена");

        DatePicker datePicker = new DatePicker();
        datePicker.setValue(LocalDate.now());

        CheckBox favoriteCheck = new CheckBox("В избранное");

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Описание (необязательно)");
        descriptionArea.setPrefRowCount(3);

        // Новые поля: сезон
        ComboBox<Season> seasonCombo = new ComboBox<>();
        if (clothingService != null) {
            seasonCombo.getItems().addAll(clothingService.getAllSeasons());
        } else {
            seasonCombo.getItems().addAll(Season.values());
        }
        seasonCombo.setValue(Season.ALL_SEASON);
        seasonCombo.setPromptText("Сезон");

        // Новые поля: теги (множественный выбор)
        ListView<String> tagsList = new ListView<>();
        if (clothingService != null) {
            tagsList.getItems().addAll(clothingService.getAvailableTags());
        } else {
            tagsList.getItems().addAll("Повседневное", "Офис", "Вечернее", "Спортивное",
                    "Праздничное", "Уютное", "Стильное", "Классика");
        }
        tagsList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        tagsList.setPrefHeight(100);

        // Заполняем поля, если редактируем существующий элемент
        if (existingItem != null) {
            nameField.setText(existingItem.getName());
            categoryCombo.setValue(existingItem.getCategory());
            sizeField.setText(existingItem.getSize());
            colorField.setText(existingItem.getColor());
            brandField.setText(existingItem.getBrand());
            priceField.setText(String.valueOf(existingItem.getPrice()));
            datePicker.setValue(existingItem.getPurchaseDate());
            favoriteCheck.setSelected(existingItem.isFavorite());
            descriptionArea.setText(existingItem.getDescription());
            seasonCombo.setValue(existingItem.getSeason());

            // Выделяем выбранные теги
            for (String tag : existingItem.getTags()) {
                int index = tagsList.getItems().indexOf(tag);
                if (index >= 0) {
                    tagsList.getSelectionModel().select(index);
                }
            }
        }

        // Добавляем элементы на форму
        int row = 0;
        grid.add(new Label("Название*:"), 0, row);
        grid.add(nameField, 1, row++);

        grid.add(new Label("Категория*:"), 0, row);
        grid.add(categoryCombo, 1, row++);

        grid.add(new Label("Размер:"), 0, row);
        grid.add(sizeField, 1, row++);

        grid.add(new Label("Цвет:"), 0, row);
        grid.add(colorField, 1, row++);

        grid.add(new Label("Бренд:"), 0, row);
        grid.add(brandField, 1, row++);

        grid.add(new Label("Цена*:"), 0, row);
        grid.add(priceField, 1, row++);

        grid.add(new Label("Дата покупки:"), 0, row);
        grid.add(datePicker, 1, row++);

        grid.add(new Label("Сезон:"), 0, row);
        grid.add(seasonCombo, 1, row++);

        grid.add(new Label("Теги:"), 0, row);
        VBox tagsBox = new VBox(5);
        tagsBox.getChildren().addAll(
                new Label("Выберите теги (Ctrl+клик):"),
                tagsList
        );
        grid.add(tagsBox, 1, row++);

        grid.add(new Label("Описание:"), 0, row);
        grid.add(descriptionArea, 1, row++);

        grid.add(favoriteCheck, 1, row);

        getDialogPane().setContent(grid);

        // Преобразование результата
        setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                return createClothingItem(
                        nameField.getText(),
                        categoryCombo.getValue(),
                        sizeField.getText(),
                        colorField.getText(),
                        brandField.getText(),
                        priceField.getText(),
                        datePicker.getValue(),
                        descriptionArea.getText(),
                        favoriteCheck.isSelected(),
                        seasonCombo.getValue(),
                        tagsList.getSelectionModel().getSelectedItems()
                );
            }
            return null;
        });
    }

    private ClothingItem createClothingItem(String name, String category, String size,
                                            String color, String brand, String priceText,
                                            LocalDate purchaseDate, String description,
                                            boolean isFavorite, Season season,
                                            List<String> selectedTags) {
        try {
            // Валидация
            if (name == null || name.trim().isEmpty()) {
                AlertDialog.show("Ошибка", "Введите название одежды");
                return null;
            }

            if (category == null || category.trim().isEmpty()) {
                AlertDialog.show("Ошибка", "Выберите категорию");
                return null;
            }

            if (priceText == null || priceText.trim().isEmpty()) {
                AlertDialog.show("Ошибка", "Введите цену");
                return null;
            }

            ClothingItem item = new ClothingItem();

            item.setName(name.trim());
            item.setCategory(category);
            item.setSize(size != null ? size.trim() : "");
            item.setColor(color != null ? color.trim() : "");
            item.setBrand(brand != null ? brand.trim() : "");

            try {
                double price = Double.parseDouble(priceText.trim().replace(',', '.'));
                item.setPrice(price);
            } catch (NumberFormatException e) {
                AlertDialog.show("Ошибка", "Введите корректную цену (например: 2999.99)");
                return null;
            }

            item.setPurchaseDate(purchaseDate);
            item.setDescription(description != null ? description.trim() : "");
            item.setFavorite(isFavorite);
            item.setSeason(season);

            // Добавляем выбранные теги
            if (selectedTags != null) {
                for (String tag : selectedTags) {
                    item.addTag(tag);
                }
            }

            return item;
        } catch (Exception e) {
            AlertDialog.show("Ошибка", "Ошибка при создании элемента: " + e.getMessage());
            return null;
        }
    }
}