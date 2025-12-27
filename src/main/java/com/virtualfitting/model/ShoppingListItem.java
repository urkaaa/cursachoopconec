package com.virtualfitting.model;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDateTime;

public class ShoppingListItem {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty category = new SimpleStringProperty();
    private final StringProperty size = new SimpleStringProperty();
    private final StringProperty color = new SimpleStringProperty();
    private final StringProperty brand = new SimpleStringProperty();
    private final DoubleProperty estimatedPrice = new SimpleDoubleProperty(0.0);
    private final IntegerProperty quantity = new SimpleIntegerProperty(1);
    private final BooleanProperty purchased = new SimpleBooleanProperty(false);
    private final StringProperty notes = new SimpleStringProperty();
    private final IntegerProperty priority = new SimpleIntegerProperty(3); // 1-высокий, 5-низкий
    private final ObjectProperty<LocalDateTime> addedDate = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDateTime> purchasedDate = new SimpleObjectProperty<>();

    public ShoppingListItem() {
        this.addedDate.set(LocalDateTime.now());
    }

    public ShoppingListItem(String name, String category) {
        this();
        this.name.set(name);
        this.category.set(category);
    }

    // Геттеры и сеттеры
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }

    public String getCategory() { return category.get(); }
    public void setCategory(String category) { this.category.set(category); }
    public StringProperty categoryProperty() { return category; }

    public String getSize() { return size.get(); }
    public void setSize(String size) { this.size.set(size); }
    public StringProperty sizeProperty() { return size; }

    public String getColor() { return color.get(); }
    public void setColor(String color) { this.color.set(color); }
    public StringProperty colorProperty() { return color; }

    public String getBrand() { return brand.get(); }
    public void setBrand(String brand) { this.brand.set(brand); }
    public StringProperty brandProperty() { return brand; }

    public double getEstimatedPrice() { return estimatedPrice.get(); }
    public void setEstimatedPrice(double price) { this.estimatedPrice.set(price); }
    public DoubleProperty estimatedPriceProperty() { return estimatedPrice; }

    public int getQuantity() { return quantity.get(); }
    public void setQuantity(int quantity) { this.quantity.set(quantity); }
    public IntegerProperty quantityProperty() { return quantity; }

    public boolean isPurchased() { return purchased.get(); }
    public void setPurchased(boolean purchased) {
        this.purchased.set(purchased);
        if (purchased) {
            this.purchasedDate.set(LocalDateTime.now());
        }
    }
    public BooleanProperty purchasedProperty() { return purchased; }

    public String getNotes() { return notes.get(); }
    public void setNotes(String notes) { this.notes.set(notes); }
    public StringProperty notesProperty() { return notes; }

    public int getPriority() { return priority.get(); }
    public void setPriority(int priority) { this.priority.set(Math.max(1, Math.min(5, priority))); }
    public IntegerProperty priorityProperty() { return priority; }

    public LocalDateTime getAddedDate() { return addedDate.get(); }
    public void setAddedDate(LocalDateTime date) { this.addedDate.set(date); }
    public ObjectProperty<LocalDateTime> addedDateProperty() { return addedDate; }

    public LocalDateTime getPurchasedDate() { return purchasedDate.get(); }
    public void setPurchasedDate(LocalDateTime date) { this.purchasedDate.set(date); }
    public ObjectProperty<LocalDateTime> purchasedDateProperty() { return purchasedDate; }

    // Вспомогательные методы
    public double getTotalPrice() {
        return estimatedPrice.get() * quantity.get();
    }

    public String getPriorityEmoji() {
        switch (priority.get()) {
            case 1: return "🔥";
            case 2: return "⭐";
            case 3: return "🔼";
            case 4: return "🔽";
            case 5: return "💤";
            default: return "📝";
        }
    }

    public String getStatusEmoji() {
        return purchased.get() ? "✅" : "🛒";
    }

    @Override
    public String toString() {
        return getStatusEmoji() + " " + name.get() + " (x" + quantity.get() + ")";
    }
}