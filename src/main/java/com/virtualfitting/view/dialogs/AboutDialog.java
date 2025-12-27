package com.virtualfitting.view.dialogs;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class AboutDialog {

    public static void show(Stage owner) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("О программе");
        alert.setHeaderText("Виртуальная Примерочная v1.0");
        alert.setContentText("Приложение для управления гардеробом и виртуальными примерками.\n\n" +
                "Разработано на JavaFX.\n" +
                "© 2024 Все права защищены.");
        alert.initOwner(owner);
        alert.showAndWait();
    }
}