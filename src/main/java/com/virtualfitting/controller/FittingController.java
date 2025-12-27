package com.virtualfitting.controller;

import com.virtualfitting.model.FittingSession;
import com.virtualfitting.service.FittingService;
import com.virtualfitting.view.dialogs.AlertDialog;
import javafx.collections.ObservableList;

import java.util.List;

public class FittingController {
    private final FittingService fittingService;

    public FittingController(FittingService fittingService) {
        this.fittingService = fittingService;
    }

    public ObservableList<FittingSession> getFittingData() {
        return fittingService.getAllFittings();
    }

    public void addFitting(FittingSession session) {
        fittingService.addFitting(session);
    }

    public void deleteFitting(FittingSession session) {
        fittingService.deleteFitting(session);
    }

    public List<FittingSession> getRecentFittings(int limit) {
        return fittingService.getRecentFittings(limit);
    }

    public int getTotalFittings() {
        return fittingService.getTotalFittings();
    }
}