package com.virtualfitting.model;

import javafx.beans.property.*;

public class Category {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty description = new SimpleStringProperty();
    private final IntegerProperty itemCount = new SimpleIntegerProperty(0);
    private final StringProperty icon = new SimpleStringProperty();

    public Category() {}

    public Category(String name) {
        this.name.set(name);
    }

    public Category(String name, String description) {
        this.name.set(name);
        this.description.set(description);
    }

    // Геттеры и сеттеры
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }

    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }

    public int getItemCount() { return itemCount.get(); }
    public void setItemCount(int count) { this.itemCount.set(count); }
    public IntegerProperty itemCountProperty() { return itemCount; }

    public String getIcon() { return icon.get(); }
    public void setIcon(String icon) { this.icon.set(icon); }
    public StringProperty iconProperty() { return icon; }

    public void incrementItemCount() {
        itemCount.set(itemCount.get() + 1);
    }

    public void decrementItemCount() {
        if (itemCount.get() > 0) {
            itemCount.set(itemCount.get() - 1);
        }
    }

    @Override
    public String toString() {
        return name.get();
    }
}