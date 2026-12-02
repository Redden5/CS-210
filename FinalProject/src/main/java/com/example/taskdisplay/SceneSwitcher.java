package com.example.taskdisplay;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SceneSwitcher {
    private static Stage mainStage;
    private static Stage displayStage;

    @FXML
    public static void openMain() throws IOException {
        mainStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(TaskApplication.class.getResource("task-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        mainStage.setScene(scene);
        mainStage.show();
    }

    @FXML
    public static void openDisplay() throws IOException {
        displayStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(TaskApplication.class.getResource("displayTasks-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        displayStage.setScene(scene);
        displayStage.show();
    }

}
