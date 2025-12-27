package com.virtualfitting.model;

import javafx.beans.property.*;
import java.time.LocalDate;
import java.util.Locale;

public class UserSettings {
    private final StringProperty userName = new SimpleStringProperty("Пользователь");
    private final StringProperty currency = new SimpleStringProperty("RUB");
    private final StringProperty dateFormat = new SimpleStringProperty("dd.MM.yyyy");
    private final BooleanProperty autoSave = new SimpleBooleanProperty(true);
    private final IntegerProperty autoSaveInterval = new SimpleIntegerProperty(5); // минуты
    private final BooleanProperty showNotifications = new SimpleBooleanProperty(true);
    private final StringProperty theme = new SimpleStringProperty("light");
    private final ObjectProperty<Locale> locale = new SimpleObjectProperty<>(new Locale("ru", "RU"));
    private final IntegerProperty itemsPerPage = new SimpleIntegerProperty(20);
    private final BooleanProperty backupEnabled = new SimpleBooleanProperty(true);
    private final IntegerProperty backupIntervalDays = new SimpleIntegerProperty(7);
    private final ObjectProperty<LocalDate> lastBackupDate = new SimpleObjectProperty<>();

    public UserSettings() {}

    // Геттеры и сеттеры
    public String getUserName() { return userName.get(); }
    public void setUserName(String name) { this.userName.set(name); }
    public StringProperty userNameProperty() { return userName; }

    public String getCurrency() { return currency.get(); }
    public void setCurrency(String currency) { this.currency.set(currency); }
    public StringProperty currencyProperty() { return currency; }

    public String getDateFormat() { return dateFormat.get(); }
    public void setDateFormat(String format) { this.dateFormat.set(format); }
    public StringProperty dateFormatProperty() { return dateFormat; }

    public boolean isAutoSave() { return autoSave.get(); }
    public void setAutoSave(boolean autoSave) { this.autoSave.set(autoSave); }
    public BooleanProperty autoSaveProperty() { return autoSave; }

    public int getAutoSaveInterval() { return autoSaveInterval.get(); }
    public void setAutoSaveInterval(int minutes) { this.autoSaveInterval.set(minutes); }
    public IntegerProperty autoSaveIntervalProperty() { return autoSaveInterval; }

    public boolean isShowNotifications() { return showNotifications.get(); }
    public void setShowNotifications(boolean show) { this.showNotifications.set(show); }
    public BooleanProperty showNotificationsProperty() { return showNotifications; }

    public String getTheme() { return theme.get(); }
    public void setTheme(String theme) { this.theme.set(theme); }
    public StringProperty themeProperty() { return theme; }

    public Locale getLocale() { return locale.get(); }
    public void setLocale(Locale locale) { this.locale.set(locale); }
    public ObjectProperty<Locale> localeProperty() { return locale; }

    public int getItemsPerPage() { return itemsPerPage.get(); }
    public void setItemsPerPage(int count) { this.itemsPerPage.set(count); }
    public IntegerProperty itemsPerPageProperty() { return itemsPerPage; }

    public boolean isBackupEnabled() { return backupEnabled.get(); }
    public void setBackupEnabled(boolean enabled) { this.backupEnabled.set(enabled); }
    public BooleanProperty backupEnabledProperty() { return backupEnabled; }

    public int getBackupIntervalDays() { return backupIntervalDays.get(); }
    public void setBackupIntervalDays(int days) { this.backupIntervalDays.set(days); }
    public IntegerProperty backupIntervalDaysProperty() { return backupIntervalDays; }

    public LocalDate getLastBackupDate() { return lastBackupDate.get(); }
    public void setLastBackupDate(LocalDate date) { this.lastBackupDate.set(date); }
    public ObjectProperty<LocalDate> lastBackupDateProperty() { return lastBackupDate; }

    // Вспомогательные методы
    public String getCurrencySymbol() {
        switch (currency.get()) {
            case "RUB": return "₽";
            case "USD": return "$";
            case "EUR": return "€";
            default: return currency.get();
        }
    }

    public String formatPrice(double price) {
        return String.format("%.2f %s", price, getCurrencySymbol());
    }

    @Override
    public String toString() {
        return "Настройки пользователя: " + userName.get();
    }
}