package com.virtualfitting.view.tabs;

import com.virtualfitting.controller.FittingController;
import com.virtualfitting.model.FittingSession;
import com.virtualfitting.utils.TableUtils;
import com.virtualfitting.view.components.FittingFormDialog;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FittingTab extends Tab {
    private final FittingController controller;
    private TableView<FittingSession> fittingTable;

    public FittingTab(FittingController controller) {
        this.controller = controller;
        initTab();
    }

    private void initTab() {
        VBox tabContent = new VBox(10);
        tabContent.setPadding(new Insets(10));

        // Создаем тулбар
        HBox toolbar = createToolbar();

        // Создаем таблицу
        fittingTable = createFittingTable();

        tabContent.getChildren().addAll(toolbar, fittingTable);
        this.setContent(tabContent);
    }

    private HBox createToolbar() {
        HBox toolbar = new HBox(10);
        toolbar.setPadding(new Insets(0, 0, 10, 0));

        Button addButton = new Button("➕ Новая примерка");
        addButton.setOnAction(e -> showAddFittingDialog());

        Button deleteButton = new Button("🗑️ Удалить");
        deleteButton.setOnAction(e -> deleteFitting());

        toolbar.getChildren().addAll(addButton, deleteButton);
        return toolbar;
    }

    private TableView<FittingSession> createFittingTable() {
        TableView<FittingSession> table = new TableView<>();
        table.setItems(controller.getFittingData());

        // Используем новую константу вместо устаревшей
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        // Колонки таблицы
        TableColumn<FittingSession, ?> dateCol = TableUtils.createDateColumn();

        TableColumn<FittingSession, String> clothingCol = new TableColumn<>("Одежда");
        clothingCol.setCellValueFactory(new PropertyValueFactory<>("clothingName"));
        clothingCol.setPrefWidth(150);

        TableColumn<FittingSession, Integer> ratingCol = createRatingColumn();

        TableColumn<FittingSession, String> occasionCol = new TableColumn<>("Случай");
        occasionCol.setCellValueFactory(new PropertyValueFactory<>("occasion"));
        occasionCol.setPrefWidth(100);

        TableColumn<FittingSession, String> notesCol = new TableColumn<>("Заметки");
        notesCol.setCellValueFactory(new PropertyValueFactory<>("notes"));
        notesCol.setPrefWidth(200);

        table.getColumns().addAll(dateCol, clothingCol, ratingCol, occasionCol, notesCol);

        return table;
    }

    private TableColumn<FittingSession, Integer> createRatingColumn() {
        TableColumn<FittingSession, Integer> ratingCol = new TableColumn<>("Оценка");
        ratingCol.setCellValueFactory(new PropertyValueFactory<>("rating"));
        ratingCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Integer rating, boolean empty) {
                super.updateItem(rating, empty);
                if (empty || rating == null) {
                    setText(null);
                } else {
                    setText("★".repeat(Math.max(0, rating)));
                }
            }
        });
        ratingCol.setPrefWidth(80);
        return ratingCol;
    }

    private void showAddFittingDialog() {
        FittingFormDialog dialog = new FittingFormDialog();
        dialog.showAndWait().ifPresent(fitting -> {
            if (fitting != null) {
                controller.addFitting(fitting);
                AlertDialog.show("Успех", "Примерка успешно добавлена!");
            }
        });
    }

    private void deleteFitting() {
        FittingSession selected = fittingTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (AlertDialog.showConfirmation(
                    "Подтверждение удаления",
                    "Удаление примерки",
                    "Вы уверены, что хотите удалить примерку?")) {

                controller.deleteFitting(selected);
                AlertDialog.show("Успех", "Примерка удалена!");
            }
        } else {
            AlertDialog.show("Внимание", "Выберите примерку для удаления");
        }
    }
}