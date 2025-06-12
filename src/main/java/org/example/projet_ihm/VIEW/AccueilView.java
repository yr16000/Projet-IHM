package org.example.projet_ihm.VIEW;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.IOException;

public class AccueilView {

    @FXML
    private void lancerNouvellePartieButtonClicked(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(event,root);
    }

    @FXML
    private void chargerAnciennePartieButtonClicked(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChargementAnciennePartie.fxml"));
        ManagerView.changerScene(event,root);
    }

    @FXML
    private void quitterButtonClicked() {
        System.exit(0);
    }
}
