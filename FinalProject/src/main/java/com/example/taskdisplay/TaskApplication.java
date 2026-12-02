package com.example.taskdisplay;

import javafx.application.Application;
import javafx.stage.Stage;
import java.io.IOException;


public class TaskApplication extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws IOException {
        SceneSwitcher.openMain();
    }
}