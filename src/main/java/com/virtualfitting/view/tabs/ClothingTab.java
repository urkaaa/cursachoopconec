package com.virtualfitting.view.tabs;

import com.virtualfitting.controller.ClothingController;
import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.service.ClothingService;
import com.virtualfitting.view.components.ClothingFormDialog;
import com.virtualfitting.view.components.FittingFormDialog;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ClothingTab extends Tab {
    private final ClothingController controller;
    private final ClothingService clothingService;
    private TableView<ClothingItem> clothingTable;
    private ComboBox<String> categoryFilter;

    public ClothingTab(ClothingController controller, ClothingService clothingService) {
        super("Одежда");
        this.controller = controller;
        this.clothingService = clothingService;
        initTab();
    }

    private void initTab() {
        VBox tabContent = new VBox(10);
        tabContent.setPadding(new Insets(10));

        // Создаем тулбар
        HBox toolbar = createToolbar();

        // Создаем фильтры
        HBox filterBox = createFilterBox();

        // Создаем таблицу
        clothingTable = createClothingTable();

        tabContent.getChildren().addAll(toolbar, filterBox, clothingTable);
        this.setContent(tabContent);
    }

    private HBox createToolbar() {
        HBox toolbar = new HBox(10);
        toolbar.setPadding(new Insets(10, 0, 10, 0));

        Button addButton = new Button("➕ Добавить");
        addButton.setOnAction(e -> showAddClothingDialog());

        Button editButton = new Button("✏️ Редактировать");
        editButton.setOnAction(e -> editClothingItem());

        Button deleteButton = new Button("🗑️ Удалить");
        deleteButton.setOnAction(e -> deleteClothingItem());

        Button addFittingButton = new Button("👗 Добавить примерку");
        addFittingButton.setOnAction(e -> addFittingForSelected());

        toolbar.getChildren().addAll(addButton, editButton, deleteButton, addFittingButton);
        return toolbar;
    }

    private HBox createFilterBox() {
        HBox filterBox = new HBox(10);
        filterBox.setPadding(new Insets(0, 0, 10, 0));

        Label filterLabel = new Label("Фильтр:");
        categoryFilter = new ComboBox<>();
        categoryFilter.getItems().add("Все категории");
        categoryFilter.getItems().addAll(controller.getAllCategories());
        categoryFilter.setValue("Все категории");

        TextField searchField = new TextField();
        searchField.setPromptText("Поиск по названию...");
        searchField.setPrefWidth(200);

        categoryFilter.setOnAction(e -> {
            String selected = categoryFilter.getValue();
            controller.filterByCategory(selected);
        });

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            controller.searchByName(newVal);
        });

        filterBox.getChildren().addAll(filterLabel, categoryFilter, searchField);
        return filterBox;
    }

    private TableView<ClothingItem> createClothingTable() {
        TableView<ClothingItem> table = new TableView<>();
        ObservableList<ClothingItem> clothingData = controller.getClothingData();
        if (clothingData != null) {
            table.setItems(clothingData);
        }

        // Используем новую константу вместо устаревшей
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        // Добавление колонок
        TableColumn<ClothingItem, String> nameCol = new TableColumn<>("Название");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);

        TableColumn<ClothingItem, String> categoryCol = new TableColumn<>("Категория");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        categoryCol.setPrefWidth(100);

        TableColumn<ClothingItem, String> sizeCol = new TableColumn<>("Размер");
        sizeCol.setCellValueFactory(new PropertyValueFactory<>("size"));
        sizeCol.setPrefWidth(80);

        TableColumn<ClothingItem, String> colorCol = new TableColumn<>("Цвет");
        colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));
        colorCol.setPrefWidth(80);

        TableColumn<ClothingItem, String> brandCol = new TableColumn<>("Бренд");
        brandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));
        brandCol.setPrefWidth(100);

        TableColumn<ClothingItem, Double> priceCol = new TableColumn<>("Цена");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setCellFactory(col -> new TableCell<ClothingItem, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f руб.", price));
                }
            }
        });
        priceCol.setPrefWidth(100);

        TableColumn<ClothingItem, Boolean> favoriteCol = new TableColumn<>("Избранное");
        favoriteCol.setCellValueFactory(new PropertyValueFactory<>("favorite"));
        favoriteCol.setCellFactory(col -> new TableCell<ClothingItem, Boolean>() {
            @Override
            protected void updateItem(Boolean favorite, boolean empty) {
                super.updateItem(favorite, empty);
                if (empty || favorite == null) {
                    setText(null);
                } else {
                    setText(favorite ? "★" : "");
                }
            }
        });
        favoriteCol.setPrefWidth(80);

        table.getColumns().addAll(
                nameCol, categoryCol, sizeCol, colorCol,
                brandCol, priceCol, favoriteCol
        );

        return table;
    }

    private void showAddClothingDialog() {
        ClothingFormDialog dialog = new ClothingFormDialog(null, clothingService);
        dialog.showAndWait().ifPresent(item -> {
            if (item != null) {
                controller.addClothing(item);
                AlertDialog.show("Успех", "Одежда успешно добавлена!");
                refreshCategoryFilter();
            }
        });
    }

    private void editClothingItem() {
        ClothingItem selected = clothingTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            ClothingFormDialog dialog = new ClothingFormDialog(selected, clothingService);
            dialog.showAndWait().ifPresent(updatedItem -> {
                if (updatedItem != null) {
                    controller.updateClothing(selected, updatedItem);
                    AlertDialog.show("Успех", "Одежда успешно обновлена!");
                }
            });
        } else {
            AlertDialog.show("Внимание", "Выберите одежду для редактирования");
        }
    }

    private void deleteClothingItem() {
        ClothingItem selected = clothingTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (AlertDialog.showConfirmation(
                    "Подтверждение удаления",
                    "Удаление одежды",
                    "Вы уверены, что хотите удалить \"" + selected.getName() + "\"?")) {

                controller.deleteClothing(selected);
                AlertDialog.show("Успех", "Одежда удалена!");
                refreshCategoryFilter();
            }
        } else {
            AlertDialog.show("Внимание", "Выберите одежду для удаления");
        }
    }

    private void addFittingForSelected() {
        ClothingItem selected = clothingTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            FittingFormDialog dialog = new FittingFormDialog(selected);
            dialog.showAndWait().ifPresent(fitting -> {
                if (fitting != null) {
                    controller.addFitting(fitting);
                    AlertDialog.show("Успех", "Примерка успешно добавлена!");
                }
            });
        } else {
            AlertDialog.show("Внимание", "Выберите одежду для примерки");
        }
    }

    private void refreshCategoryFilter() {
        if (categoryFilter != null) {
            String currentValue = categoryFilter.getValue();
            categoryFilter.getItems().clear();
            categoryFilter.getItems().add("Все категории");
            categoryFilter.getItems().addAll(controller.getAllCategories());

            // Восстанавливаем выбранное значение
            if (categoryFilter.getItems().contains(currentValue)) {
                categoryFilter.setValue(currentValue);
            } else {
                categoryFilter.setValue("Все категории");
            }
        }
    }
}