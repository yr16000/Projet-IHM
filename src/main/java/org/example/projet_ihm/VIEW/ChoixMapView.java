package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;

import java.io.IOException;

public class ChoixMapView {


    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleGenererMap(ActionEvent actionEvent) {
    }

    public void handleCreerMap(ActionEvent actionEvent) {
    }

    public void handleFlecheGauche(ActionEvent actionEvent) {
    }

    public void handleFlecheDroite(ActionEvent actionEvent) {
    }

    public void handleContinuer(ActionEvent actionEvent) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
