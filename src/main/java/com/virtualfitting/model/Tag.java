package com.virtualfitting.model;

import javafx.beans.property.*;
import java.time.LocalDateTime;

public class Tag {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty color = new SimpleStringProperty("#4CAF50"); // Зеленый по умолчанию
    private final IntegerProperty usageCount = new SimpleIntegerProperty(0);
    private final ObjectProperty<LocalDateTime> createdDate = new SimpleObjectProperty<>();
    private final StringProperty description = new SimpleStringProperty();

    public Tag() {
        this.createdDate.set(LocalDateTime.now());
    }

    public Tag(String name) {
        this();
        this.name.set(name);
    }

    public Tag(String name, String color) {
        this(name);
        this.color.set(color);
    }

    // Геттеры и сеттеры
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }

    public String getColor() { return color.get(); }
    public void setColor(String color) { this.color.set(color); }
    public StringProperty colorProperty() { return color; }

    public int getUsageCount() { return usageCount.get(); }
    public void setUsageCount(int count) { this.usageCount.set(count); }
    public IntegerProperty usageCountProperty() { return usageCount; }

    public LocalDateTime getCreatedDate() { return createdDate.get(); }
    public void setCreatedDate(LocalDateTime date) { this.createdDate.set(date); }
    public ObjectProperty<LocalDateTime> createdDateProperty() { return createdDate; }

    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }

    // Вспомогательные методы
    public void incrementUsage() {
        usageCount.set(usageCount.get() + 1);
    }

    public void decrementUsage() {
        if (usageCount.get() > 0) {
            usageCount.set(usageCount.get() - 1);
        }
    }

    public String getCssStyle() {
        return String.format("-fx-background-color: %s; -fx-text-fill: white;", color.get());
    }

    @Override
    public String toString() {
        return name.get();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Tag tag = (Tag) obj;
        return name.get().equals(tag.name.get());
    }

    @Override
    public int hashCode() {
        return name.get().hashCode();
    }
}