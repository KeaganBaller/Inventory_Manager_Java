package edu.uno.csci2830.inventoryapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    private Stage stage;
    private Scene mainScene;
    private Scene addProductScene;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        mainScene = createMainScene();
        addProductScene = createAddProductScene();

        stage.setTitle("Inventory Tracker");
        stage.setScene(mainScene);
        stage.show();
    }
    private Scene createMainScene() {
        Label titleLabel = new Label("Inventory Tracker");

        TextArea inventoryArea = new TextArea();
        inventoryArea.setEditable(false);
        inventoryArea.setWrapText(true);
        inventoryArea.setText("Inventory Placeholder");
        inventoryArea.setPrefHeight(200);

        Button addProductButton=new Button("Add Product");
        Button saveButton = new Button("Save");
        Button loadButton = new Button("Load");

        addProductButton.setOnAction(e ->stage.setScene(addProductScene));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                titleLabel,
                inventoryArea,
                addProductButton,
                saveButton,
                loadButton
        );
        return new Scene(layout, 450, 350);
    }

    private Scene createAddProductScene() {
        Label titleLabel=new Label("Add Product");
        TextField nameField = new TextField();
        nameField.setPromptText("Product name");
        TextField quantityField=new TextField();
        quantityField.setPromptText("Quantity");
        TextField priceField=new TextField();
        priceField.setPromptText("Price");
        Button submitButton = new Button("Submit");
        Button backButton = new Button("Back");

        backButton.setOnAction(e ->stage.setScene(mainScene));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                titleLabel,
                nameField,
                quantityField,
                priceField,
                submitButton,
                backButton
        );
        return new Scene(layout, 400, 300);
    }

    public static void main(String[] args) {
        launch(args);
    }
}