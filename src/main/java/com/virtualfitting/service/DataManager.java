package com.virtualfitting.service;

import com.virtualfitting.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class DataManager {
    private static final String CLOTHING_FILE = "data/clothing.txt";
    private static final String FITTINGS_FILE = "data/fittings.txt";
    private static final String OUTFITS_FILE = "data/outfits.txt";
    private static final String SHOPPING_FILE = "data/shopping.txt";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public DataManager() {
        new File("data").mkdirs();
    }

    // ========== Одежда ==========
    public void saveClothing(ObservableList<ClothingItem> clothingItems) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CLOTHING_FILE))) {
            for (ClothingItem item : clothingItems) {
                // Собираем теги в строку через запятую
                String tagsStr = String.join(",", item.getTags());

                writer.write(String.format(Locale.US, "%s|%s|%s|%s|%s|%.2f|%s|%s|%s|%s|%s",
                        escape(item.getName()),
                        escape(item.getCategory()),
                        escape(item.getSize()),
                        escape(item.getColor()),
                        escape(item.getBrand()),
                        item.getPrice(),
                        item.getPurchaseDate() != null ? item.getPurchaseDate().format(DATE_FORMATTER) : "",
                        item.isFavorite(),
                        escape(item.getDescription()),
                        item.getSeason().name(),
                        escape(tagsStr)
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении одежды: " + e.getMessage());
        }
    }

    public ObservableList<ClothingItem> loadClothing() {
        File file = new File(CLOTHING_FILE);
        if (!file.exists()) {
            return FXCollections.observableArrayList();
        }

        ObservableList<ClothingItem> items = FXCollections.observableArrayList();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length < 8) continue;

                try {
                    ClothingItem item = new ClothingItem();
                    item.setName(unescape(parts[0]));
                    item.setCategory(unescape(parts[1]));
                    item.setSize(unescape(parts[2]));
                    item.setColor(unescape(parts[3]));
                    item.setBrand(unescape(parts[4]));

                    // Цена
                    if (!parts[5].isEmpty()) {
                        try {
                            double price = Double.parseDouble(parts[5].replace(',', '.'));
                            item.setPrice(price);
                        } catch (NumberFormatException e) {
                            item.setPrice(0.0);
                        }
                    }

                    // Дата покупки
                    if (!parts[6].isEmpty()) {
                        try {
                            LocalDate date = LocalDate.parse(parts[6], DATE_FORMATTER);
                            item.setPurchaseDate(date);
                        } catch (DateTimeParseException e) {
                            item.setPurchaseDate(LocalDate.now());
                        }
                    }

                    // Избранное
                    if (!parts[7].isEmpty()) {
                        item.setFavorite(Boolean.parseBoolean(parts[7]));
                    }

                    // Описание
                    if (parts.length > 8 && !parts[8].isEmpty()) {
                        item.setDescription(unescape(parts[8]));
                    }

                    // Сезон
                    if (parts.length > 9 && !parts[9].isEmpty()) {
                        try {
                            Season season = Season.valueOf(parts[9]);
                            item.setSeason(season);
                        } catch (IllegalArgumentException e) {
                            item.setSeason(Season.ALL_SEASON);
                        }
                    }

                    // Теги
                    if (parts.length > 10 && !parts[10].isEmpty()) {
                        String tagsStr = unescape(parts[10]);
                        if (!tagsStr.isEmpty()) {
                            List<String> tags = Arrays.asList(tagsStr.split(","));
                            item.setTags(tags);
                        }
                    }

                    items.add(item);
                } catch (Exception e) {
                    System.err.println("Ошибка при загрузке одежды: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке одежды: " + e.getMessage());
        }
        return items;
    }

    // ========== Примерки (существующий код) ==========
    public void saveFittings(ObservableList<FittingSession> fittings) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FITTINGS_FILE))) {
            for (FittingSession session : fittings) {
                writer.write(String.format("%s|%s|%d|%s|%s",
                        escape(session.getClothingName()),
                        session.getFittingDate() != null ? session.getFittingDate().format(DATE_TIME_FORMATTER) : "",
                        session.getRating(),
                        escape(session.getOccasion()),
                        escape(session.getNotes())
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении примерок: " + e.getMessage());
        }
    }

    public ObservableList<FittingSession> loadFittings() {
        File file = new File(FITTINGS_FILE);
        if (!file.exists()) {
            return FXCollections.observableArrayList();
        }

        ObservableList<FittingSession> fittings = FXCollections.observableArrayList();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length < 5) continue;

                try {
                    FittingSession session = new FittingSession(unescape(parts[0]));

                    if (!parts[1].isEmpty()) {
                        try {
                            LocalDateTime date = LocalDateTime.parse(parts[1], DATE_TIME_FORMATTER);
                            session.setFittingDate(date);
                        } catch (DateTimeParseException e) {
                            session.setFittingDate(LocalDateTime.now());
                        }
                    }

                    if (!parts[2].isEmpty()) {
                        try {
                            int rating = Integer.parseInt(parts[2]);
                            session.setRating(rating);
                        } catch (NumberFormatException e) {
                            session.setRating(5);
                        }
                    }

                    session.setOccasion(unescape(parts[3]));
                    session.setNotes(unescape(parts[4]));

                    fittings.add(session);
                } catch (Exception e) {
                    System.err.println("Ошибка при загрузке примерки: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке примерок: " + e.getMessage());
        }
        return fittings;
    }

    // ========== Комплекты ==========
    public void saveOutfits(ObservableList<Outfit> outfits) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTFITS_FILE))) {
            for (Outfit outfit : outfits) {
                String clothingStr = String.join(",", outfit.getClothingItems());
                String tagsStr = String.join(",", outfit.getTags());

                writer.write(String.format("%s|%s|%s|%d|%s|%s|%s|%s",
                        escape(outfit.getName()),
                        escape(outfit.getDescription()),
                        outfit.getCreatedDate() != null ? outfit.getCreatedDate().format(DATE_TIME_FORMATTER) : "",
                        outfit.getRating(),
                        escape(outfit.getOccasion()),
                        outfit.isFavorite(),
                        escape(clothingStr),
                        escape(tagsStr)
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении комплектов: " + e.getMessage());
        }
    }

    public ObservableList<Outfit> loadOutfits() {
        File file = new File(OUTFITS_FILE);
        if (!file.exists()) {
            return FXCollections.observableArrayList();
        }

        ObservableList<Outfit> outfits = FXCollections.observableArrayList();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length < 6) continue;

                try {
                    Outfit outfit = new Outfit(unescape(parts[0]));
                    outfit.setDescription(unescape(parts[1]));

                    if (!parts[2].isEmpty()) {
                        try {
                            LocalDateTime date = LocalDateTime.parse(parts[2], DATE_TIME_FORMATTER);
                            outfit.setCreatedDate(date);
                        } catch (DateTimeParseException e) {
                            outfit.setCreatedDate(LocalDateTime.now());
                        }
                    }

                    if (!parts[3].isEmpty()) {
                        try {
                            int rating = Integer.parseInt(parts[3]);
                            outfit.setRating(rating);
                        } catch (NumberFormatException e) {
                            outfit.setRating(0);
                        }
                    }

                    outfit.setOccasion(unescape(parts[4]));

                    if (!parts[5].isEmpty()) {
                        outfit.setFavorite(Boolean.parseBoolean(parts[5]));
                    }

                    // Элементы одежды
                    if (parts.length > 6 && !parts[6].isEmpty()) {
                        String clothingStr = unescape(parts[6]);
                        if (!clothingStr.isEmpty()) {
                            outfit.getClothingItems().addAll(Arrays.asList(clothingStr.split(",")));
                        }
                    }

                    // Теги
                    if (parts.length > 7 && !parts[7].isEmpty()) {
                        String tagsStr = unescape(parts[7]);
                        if (!tagsStr.isEmpty()) {
                            outfit.getTags().addAll(Arrays.asList(tagsStr.split(",")));
                        }
                    }

                    outfits.add(outfit);
                } catch (Exception e) {
                    System.err.println("Ошибка при загрузке комплекта: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке комплектов: " + e.getMessage());
        }
        return outfits;
    }

    // ========== Список покупок ==========
    public void saveShoppingList(ObservableList<ShoppingListItem> shoppingList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SHOPPING_FILE))) {
            for (ShoppingListItem item : shoppingList) {
                writer.write(String.format(Locale.US, "%s|%s|%s|%s|%s|%.2f|%d|%s|%s|%d|%s",
                        escape(item.getName()),
                        escape(item.getCategory()),
                        escape(item.getSize()),
                        escape(item.getColor()),
                        escape(item.getBrand()),
                        item.getEstimatedPrice(),
                        item.getQuantity(),
                        item.isPurchased(),
                        escape(item.getNotes()),
                        item.getPriority(),
                        item.getAddedDate() != null ? item.getAddedDate().format(DATE_TIME_FORMATTER) : ""
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении списка покупок: " + e.getMessage());
        }
    }

    public ObservableList<ShoppingListItem> loadShoppingList() {
        File file = new File(SHOPPING_FILE);
        if (!file.exists()) {
            return FXCollections.observableArrayList();
        }

        ObservableList<ShoppingListItem> items = FXCollections.observableArrayList();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length < 8) continue;

                try {
                    ShoppingListItem item = new ShoppingListItem(
                            unescape(parts[0]),
                            unescape(parts[1])
                    );

                    item.setSize(unescape(parts[2]));
                    item.setColor(unescape(parts[3]));
                    item.setBrand(unescape(parts[4]));

                    if (!parts[5].isEmpty()) {
                        try {
                            double price = Double.parseDouble(parts[5].replace(',', '.'));
                            item.setEstimatedPrice(price);
                        } catch (NumberFormatException e) {
                            item.setEstimatedPrice(0.0);
                        }
                    }

                    if (!parts[6].isEmpty()) {
                        try {
                            int quantity = Integer.parseInt(parts[6]);
                            item.setQuantity(quantity);
                        } catch (NumberFormatException e) {
                            item.setQuantity(1);
                        }
                    }

                    if (!parts[7].isEmpty()) {
                        item.setPurchased(Boolean.parseBoolean(parts[7]));
                    }

                    if (parts.length > 8 && !parts[8].isEmpty()) {
                        item.setNotes(unescape(parts[8]));
                    }

                    if (parts.length > 9 && !parts[9].isEmpty()) {
                        try {
                            int priority = Integer.parseInt(parts[9]);
                            item.setPriority(priority);
                        } catch (NumberFormatException e) {
                            item.setPriority(3);
                        }
                    }

                    items.add(item);
                } catch (Exception e) {
                    System.err.println("Ошибка при загрузке элемента списка покупок: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке списка покупок: " + e.getMessage());
        }
        return items;
    }

    // ========== Вспомогательные методы ==========
    private String escape(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                .replace("|", "\\|")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private String unescape(String str) {
        if (str == null) return "";
        return str.replace("\\r", "\r")
                .replace("\\n", "\n")
                .replace("\\|", "|")
                .replace("\\\\", "\\");
    }
}