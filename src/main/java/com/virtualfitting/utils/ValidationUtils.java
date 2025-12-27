package com.virtualfitting.utils;

import com.virtualfitting.view.dialogs.AlertDialog;

public class ValidationUtils {

    public static boolean validateClothingData(String name, String category, String priceText) {
        if (name == null || name.trim().isEmpty()) {
            AlertDialog.show("Ошибка", "Введите название одежды");
            return false;
        }

        if (category == null || category.trim().isEmpty()) {
            AlertDialog.show("Ошибка", "Выберите категорию");
            return false;
        }

        if (priceText == null || priceText.trim().isEmpty()) {
            AlertDialog.show("Ошибка", "Введите цену");
            return false;
        }

        try {
            Double.parseDouble(priceText.trim());
        } catch (NumberFormatException e) {
            AlertDialog.show("Ошибка", "Введите корректную цену (например: 2999.99)");
            return false;
        }

        return true;
    }

    public static Double parsePrice(String priceText) {
        try {
            return Double.parseDouble(priceText.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}