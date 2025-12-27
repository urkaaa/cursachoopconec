package com.virtualfitting.service;

import com.virtualfitting.model.FittingSession;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FittingService {
    private final ObservableList<FittingSession> fittingSessions;
    private final DataManager dataManager;

    public FittingService() {
        this.dataManager = new DataManager();
        this.fittingSessions = dataManager.loadFittings();

        if (fittingSessions.isEmpty()) {
            addTestData();
        }

        sortByDateDesc();
    }

    private void addTestData() {
        FittingSession session1 = new FittingSession("Черное платье");
        session1.setRating(5);
        session1.setOccasion("Вечеринка");
        session1.setNotes("Отличное платье для вечеринки!");
        session1.setFittingDate(LocalDateTime.now().minusDays(2));

        FittingSession session2 = new FittingSession("Синие джинсы");
        session2.setRating(4);
        session2.setOccasion("Повседневное");
        session2.setNotes("Удобные джинсы для ежедневной носки");
        session2.setFittingDate(LocalDateTime.now().minusDays(5));

        FittingSession session3 = new FittingSession("Белая футболка");
        session3.setRating(3);
        session3.setOccasion("Спорт");
        session3.setNotes("Хорошая для тренировок");
        session3.setFittingDate(LocalDateTime.now().minusDays(7));

        fittingSessions.addAll(session1, session2, session3);
        saveData();
    }

    public ObservableList<FittingSession> getAllFittings() {
        return fittingSessions;
    }

    public void addFitting(FittingSession session) {
        fittingSessions.add(session);
        sortByDateDesc();
        saveData();
    }

    public void deleteFitting(FittingSession session) {
        fittingSessions.remove(session);
        saveData();
    }

    public List<FittingSession> getFittingsForClothing(String clothingName) {
        return fittingSessions.stream()
                .filter(session -> clothingName.equals(session.getClothingName()))
                .collect(Collectors.toList());
    }

    public double getAverageRatingForClothing(String clothingName) {
        List<FittingSession> sessions = getFittingsForClothing(clothingName);
        if (sessions.isEmpty()) return 0;

        return sessions.stream()
                .mapToInt(FittingSession::getRating)
                .average()
                .orElse(0.0);
    }

    public int getTotalFittings() {
        return fittingSessions.size();
    }

    public int getTotalFittingsForClothing(String clothingName) {
        return getFittingsForClothing(clothingName).size();
    }

    public List<FittingSession> getRecentFittings(int limit) {
        return fittingSessions.stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    private void sortByDateDesc() {
        fittingSessions.sort(Comparator.comparing(
                FittingSession::getFittingDate,
                Comparator.nullsLast(Comparator.reverseOrder())
        ));
    }

    private void saveData() {
        dataManager.saveFittings(fittingSessions);
    }
}