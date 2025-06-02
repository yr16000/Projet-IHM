package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class SelectionSkinView {
    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleChangerTeteGauche(ActionEvent actionEvent) {
    }

    public void handleChangerTeteDroite(ActionEvent actionEvent) {
    }

    public void handleChangerCorpsGauche(ActionEvent actionEvent) {
    }

    public void handleChangerCorpsDroite(ActionEvent actionEvent) {
    }

    public void handleCommencerPartie(ActionEvent actionEvent) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
