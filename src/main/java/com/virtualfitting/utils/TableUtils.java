package com.virtualfitting.utils;

import com.virtualfitting.model.ClothingItem;
import com.virtualfitting.model.FittingSession;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Callback;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TableUtils {

    public static TableColumn<ClothingItem, Double> createPriceColumn() {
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
        return priceCol;
    }

    public static TableColumn<ClothingItem, Boolean> createFavoriteColumn() {
        TableColumn<ClothingItem, Boolean> favoriteCol = new TableColumn<>("Избранное");
        favoriteCol.setCellValueFactory(new PropertyValueFactory<>("favorite"));
        favoriteCol.setCellFactory(col -> new TableCell<ClothingItem, Boolean>() {
            @Override
            protected void updateItem(Boolean favorite, boolean empty) {
                super.updateItem(favorite, empty);
                if (empty || favorite == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(favorite ? "★" : "");
                }
            }
        });
        favoriteCol.setPrefWidth(80);
        return favoriteCol;
    }

    public static TableColumn<FittingSession, LocalDateTime> createDateColumn() {
        TableColumn<FittingSession, LocalDateTime> dateCol = new TableColumn<>("Дата и время");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("fittingDate"));
        dateCol.setCellFactory(col -> new TableCell<FittingSession, LocalDateTime>() {
            @Override
            protected void updateItem(LocalDateTime date, boolean empty) {
                super.updateItem(date, empty);
                if (empty || date == null) {
                    setText(null);
                } else {
                    setText(date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
                }
            }
        });
        dateCol.setPrefWidth(150);
        return dateCol;
    }
}