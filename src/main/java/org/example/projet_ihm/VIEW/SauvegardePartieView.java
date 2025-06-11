package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class SauvegardePartieView {
    public void handleConfirmer(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleAnnuler(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
