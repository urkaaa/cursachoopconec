package com.virtualfitting.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {

    private static EventBus instance;
    private final Map<String, Consumer<Object>> eventHandlers;

    private EventBus() {
        eventHandlers = new HashMap<>();
    }

    public static EventBus getInstance() {
        if (instance == null) {
            instance = new EventBus();
        }
        return instance;
    }

    public void subscribe(String eventType, Consumer<Object> handler) {
        eventHandlers.put(eventType, handler);
    }

    public void publish(String eventType, Object data) {
        Consumer<Object> handler = eventHandlers.get(eventType);
        if (handler != null) {
            handler.accept(data);
        }
    }

    // Типы событий
    public static class Events {
        public static final String CLOTHING_ADDED = "clothing_added";
        public static final String CLOTHING_UPDATED = "clothing_updated";
        public static final String CLOTHING_DELETED = "clothing_deleted";
        public static final String FITTING_ADDED = "fitting_added";
        public static final String TAB_CHANGED = "tab_changed";
    }
}