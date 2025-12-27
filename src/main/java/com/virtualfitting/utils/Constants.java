package com.virtualfitting.utils;

public class Constants {

    // Категории одежды
    public static final String[] CLOTHING_CATEGORIES = {
            "Верхняя одежда", "Платья", "Брюки", "Юбки",
            "Футболки", "Рубашки", "Обувь", "Аксессуары", "Другое"
    };

    // Случаи для примерок
    public static final String[] FITTING_OCCASIONS = {
            "Повседневное", "Работа", "Вечеринка",
            "Свидание", "Спорт", "Формальное", "Другое"
    };

    // Оценки
    public static final Integer[] RATINGS = {1, 2, 3, 4, 5};

    // Стили CSS
    public static final String STYLE_BOLD = "-fx-font-weight: bold;";
    public static final String STYLE_TITLE = "-fx-font-size: 18px; -fx-font-weight: bold;";
    public static final String STYLE_SUBTITLE = "-fx-font-size: 16px; -fx-font-weight: bold;";
    public static final String STYLE_STAT_VALUE = "-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;";

    // Размеры окон
    public static final int WINDOW_WIDTH = 1100;
    public static final int WINDOW_HEIGHT = 700;

    // Отступы
    public static final javafx.geometry.Insets DEFAULT_PADDING =
            new javafx.geometry.Insets(10);
    public static final javafx.geometry.Insets DIALOG_PADDING =
            new javafx.geometry.Insets(20, 150, 10, 10);
}