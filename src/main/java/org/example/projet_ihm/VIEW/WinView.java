package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;

import java.io.IOException;

public class WinView {
    @FXML
    private Label labelTemps;


    public void setTempsEcoule(long millis) {
        long secondes = millis / 1000;
        long minutes = secondes / 60;
        secondes %= 60;

        String texte = String.format("Tu as gagné en %02d:%02d", minutes, secondes);
        labelTemps.setText(texte);
    }

    public void handleRejouer(ActionEvent actionEvent) {
    }

    public void handleRetourAccueil(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
