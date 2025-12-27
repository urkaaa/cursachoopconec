package com.virtualfitting;

import com.virtualfitting.controller.MainController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Создание основного контроллера
        MainController mainController = new MainController(primaryStage);

        // Настройка главного окна
        Scene scene = new Scene(mainController.getView(), 1100, 700);
        primaryStage.setTitle("Виртуальная Примерочная");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}