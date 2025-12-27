package com.virtualfitting.model;

public enum Season {
    WINTER("Зима", "❄️", 1),
    SPRING("Весна", "🌱", 2),
    SUMMER("Лето", "☀️", 3),
    AUTUMN("Осень", "🍂", 4),
    ALL_SEASON("Всесезонная", "🌎", 5);

    private final String displayName;
    private final String emoji;
    private final int order;

    Season(String displayName, String emoji, int order) {
        this.displayName = displayName;
        this.emoji = emoji;
        this.order = order;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getEmoji() {
        return emoji;
    }

    public int getOrder() {
        return order;
    }

    public String getFullName() {
        return emoji + " " + displayName;
    }

    @Override
    public String toString() {
        return getFullName();
    }

    public static Season fromString(String text) {
        for (Season season : Season.values()) {
            if (season.displayName.equalsIgnoreCase(text) ||
                    season.name().equalsIgnoreCase(text)) {
                return season;
            }
        }
        return ALL_SEASON;
    }
}