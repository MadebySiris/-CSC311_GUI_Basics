package com.example.csc311_gui_basics;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private Label nameLabel;

    private double scale = 1.0;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void shrinkText() {
        scale -= 0.2;
        if (scale < 0.2) {
            scale = 0.2; // Minimum scale
        }
        nameLabel.setScaleX(scale);
        nameLabel.setScaleY(scale);
        System.out.println("Scale: " + scale);
    }

    @FXML
    protected void enlargeText() {
        scale += 0.2;
        if (scale > 3.0) {
            scale = 3.0; // Maximum scale
        }
        nameLabel.setScaleX(scale);
        nameLabel.setScaleY(scale);
        System.out.println("Scale: " + scale);
    }
}
