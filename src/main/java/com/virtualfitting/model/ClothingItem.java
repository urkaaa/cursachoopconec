package com.virtualfitting.model;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClothingItem {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty category = new SimpleStringProperty();
    private final StringProperty size = new SimpleStringProperty();
    private final StringProperty color = new SimpleStringProperty();
    private final StringProperty brand = new SimpleStringProperty();
    private final DoubleProperty price = new SimpleDoubleProperty();
    private final ObjectProperty<LocalDate> purchaseDate = new SimpleObjectProperty<>();
    private final BooleanProperty favorite = new SimpleBooleanProperty();
    private final StringProperty description = new SimpleStringProperty();

    // Новые поля для связи с другими моделями
    private final ObjectProperty<Season> season = new SimpleObjectProperty<>(Season.ALL_SEASON);
    private final ObservableList<String> tags = FXCollections.observableArrayList();

    public ClothingItem() {
        this.purchaseDate.set(LocalDate.now());
    }

    public ClothingItem(String name, String category, String size, String color,
                        String brand, double price) {
        this();
        this.name.set(name);
        this.category.set(category);
        this.size.set(size);
        this.color.set(color);
        this.brand.set(brand);
        this.price.set(price);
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

    public double getPrice() { return price.get(); }
    public void setPrice(double price) { this.price.set(price); }
    public DoubleProperty priceProperty() { return price; }

    public LocalDate getPurchaseDate() { return purchaseDate.get(); }
    public void setPurchaseDate(LocalDate date) { this.purchaseDate.set(date); }
    public ObjectProperty<LocalDate> purchaseDateProperty() { return purchaseDate; }

    public boolean isFavorite() { return favorite.get(); }
    public void setFavorite(boolean favorite) { this.favorite.set(favorite); }
    public BooleanProperty favoriteProperty() { return favorite; }

    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }

    // Новые геттеры и сеттеры
    public Season getSeason() { return season.get(); }
    public void setSeason(Season season) { this.season.set(season); }
    public ObjectProperty<Season> seasonProperty() { return season; }

    public ObservableList<String> getTags() { return tags; }
    public void setTags(List<String> tags) {
        this.tags.setAll(tags);
    }

    public void addTag(String tag) {
        if (!tags.contains(tag)) {
            tags.add(tag);
        }
    }

    public void removeTag(String tag) {
        tags.remove(tag);
    }

    @Override
    public String toString() {
        return name.get();
    }
}