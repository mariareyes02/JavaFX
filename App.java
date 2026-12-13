package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(App.class.getResource("primary.fxml"));
        scene = new Scene(root, 400, 400);
        stage.setTitle("-- Calculator --");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public static void setRoot(String name) throws IOException {
        Parent root = FXMLLoader.load(App.class.getResource(name + ".fxml"));
        scene.setRoot(root);
    }
}