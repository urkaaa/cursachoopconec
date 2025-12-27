package com.virtualfitting.model;

import javafx.beans.property.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FittingSession implements Serializable {
    private static final long serialVersionUID = 1L;

    private transient StringProperty clothingName = new SimpleStringProperty();
    private transient ObjectProperty<LocalDateTime> fittingDate = new SimpleObjectProperty<>();
    private transient StringProperty notes = new SimpleStringProperty();
    private transient IntegerProperty rating = new SimpleIntegerProperty();
    private transient StringProperty occasion = new SimpleStringProperty();

    // Поля для сериализации
    private String clothingNameValue;
    private LocalDateTime fittingDateValue;
    private String notesValue;
    private int ratingValue;
    private String occasionValue;

    public FittingSession() {
        this.fittingDate.set(LocalDateTime.now());
    }

    public FittingSession(String clothingName) {
        this();
        this.clothingName.set(clothingName);
    }

    // Методы для сериализации
    private void writeObject(ObjectOutputStream out) throws IOException {
        clothingNameValue = getClothingName();
        fittingDateValue = getFittingDate();
        notesValue = getNotes();
        ratingValue = getRating();
        occasionValue = getOccasion();

        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();

        clothingName = new SimpleStringProperty(clothingNameValue);
        fittingDate = new SimpleObjectProperty<>(fittingDateValue);
        notes = new SimpleStringProperty(notesValue);
        rating = new SimpleIntegerProperty(ratingValue);
        occasion = new SimpleStringProperty(occasionValue);
    }

    // Геттеры и сеттеры
    public String getClothingName() { return clothingName.get(); }
    public void setClothingName(String name) { this.clothingName.set(name); }
    public StringProperty clothingNameProperty() { return clothingName; }

    public LocalDateTime getFittingDate() { return fittingDate.get(); }
    public void setFittingDate(LocalDateTime date) { this.fittingDate.set(date); }
    public ObjectProperty<LocalDateTime> fittingDateProperty() { return fittingDate; }

    public String getFormattedDate() {
        if (fittingDate.get() != null) {
            return fittingDate.get().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
        }
        return "";
    }

    public String getNotes() { return notes.get(); }
    public void setNotes(String notes) { this.notes.set(notes); }
    public StringProperty notesProperty() { return notes; }

    public int getRating() { return rating.get(); }
    public void setRating(int rating) { this.rating.set(rating); }
    public IntegerProperty ratingProperty() { return rating; }

    public String getOccasion() { return occasion.get(); }
    public void setOccasion(String occasion) { this.occasion.set(occasion); }
    public StringProperty occasionProperty() { return occasion; }

    @Override
    public String toString() {
        return clothingName.get() + " - " + getFormattedDate();
    }
}