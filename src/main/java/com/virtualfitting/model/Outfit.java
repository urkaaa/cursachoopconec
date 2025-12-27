package com.virtualfitting.model;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDateTime;

public class Outfit {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty description = new SimpleStringProperty();
    private final ObjectProperty<LocalDateTime> createdDate = new SimpleObjectProperty<>();
    private final IntegerProperty rating = new SimpleIntegerProperty(0);
    private final StringProperty occasion = new SimpleStringProperty();
    private final BooleanProperty favorite = new SimpleBooleanProperty(false);
    private final ObservableList<String> clothingItems = FXCollections.observableArrayList();
    private final ObservableList<String> tags = FXCollections.observableArrayList();

    public Outfit() {
        this.createdDate.set(LocalDateTime.now());
    }

    public Outfit(String name) {
        this();
        this.name.set(name);
    }

    // Геттеры и сеттеры
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }

    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }

    public LocalDateTime getCreatedDate() { return createdDate.get(); }
    public void setCreatedDate(LocalDateTime date) { this.createdDate.set(date); }
    public ObjectProperty<LocalDateTime> createdDateProperty() { return createdDate; }

    public int getRating() { return rating.get(); }
    public void setRating(int rating) { this.rating.set(rating); }
    public IntegerProperty ratingProperty() { return rating; }

    public String getOccasion() { return occasion.get(); }
    public void setOccasion(String occasion) { this.occasion.set(occasion); }
    public StringProperty occasionProperty() { return occasion; }

    public boolean isFavorite() { return favorite.get(); }
    public void setFavorite(boolean favorite) { this.favorite.set(favorite); }
    public BooleanProperty favoriteProperty() { return favorite; }

    public ObservableList<String> getClothingItems() { return clothingItems; }
    public ObservableList<String> getTags() { return tags; }

    public void addClothingItem(String itemName) {
        if (!clothingItems.contains(itemName)) {
            clothingItems.add(itemName);
        }
    }

    public void removeClothingItem(String itemName) {
        clothingItems.remove(itemName);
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
        return name.get() + " (" + clothingItems.size() + " предметов)";
    }
}