package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import org.example.projet_ihm.MODEL.Humain;
import org.example.projet_ihm.MODEL.Plateau;

import java.io.IOException;

public class GameOverView {
    @FXML
    private Label labelScore;

    public void setNombreHumainsTues(Plateau plateau) {
        long nbRestants = plateau.getContenu().stream()
                .filter(e -> e instanceof Humain)
                .count();
        long nbTues = 100 - nbRestants;

        labelScore.setText("Tu as tué " + nbTues + " Humains");
    }

    public void handleRejouer(ActionEvent actionEvent) {
    }

    public void handleRetourAccueil(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
