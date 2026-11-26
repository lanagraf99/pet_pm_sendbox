package com.github.lanagraf99.javafx_hello;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.geometry.Insets;

import java.awt.*;

public class HelloApp extends Application {

    @Override
    public void start(Stage primaryStage) {

        TextField nameField = new TextField();
        nameField.setPromptText("Введите ваше имя");

        Label greetingLabel = new Label();

        Button btn = new Button("Поздороваться");
        btn.setOnAction(event -> {
            String name = nameField.getText();
            greetingLabel.setText("Привет, " + name + "!");
        });

        VBox layout = new VBox(10);
        layout.getChildren().addAll(nameField, btn, greetingLabel);

        Scene scene = new Scene(layout, 300, 250);
        primaryStage.setTitle("My first form");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}