package com.example.blogdenotas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MainView.fxml"));
        Parent root = loader.load();
        primaryStage.setTitle("Blog de Notas - MVC JavaFX");
        primaryStage.setScene(new Scene(root, 900, 560));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
