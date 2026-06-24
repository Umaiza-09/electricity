package com.example.electricity;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class electricityApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxml = new FXMLLoader(electricityApp.class.getResource("main.fxml"));
        Scene scene = new Scene(fxml.load());
        stage.setTitle("Electricity Information App");
        stage.setScene(scene);
        stage.show();
    }
}
