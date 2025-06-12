package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;

public class WinView {
    @FXML
    private Label labelTemps;
    private Plateau plateauInitial;

    public void setPlateauInitial(Plateau plateauInitial) {
        this.plateauInitial = plateauInitial;
    }


    public void setTempsEcoule(long millis) {
        long secondes = millis / 1000;
        long minutes = secondes / 60;
        secondes %= 60;

        String texte = String.format("Tu as gagné en %02d:%02d", minutes, secondes)+" secondes";
        labelTemps.setText(texte);
    }

    private Plateau clonerPlateau(Plateau original) {
        Plateau clone = new Plateau();
        for (ENTITE e : original.getContenu()) {
            if (e instanceof Humain h) {
                clone.ajouterEntite(new Humain(h.getPosx(), h.getPosy()));
            } else if (e instanceof Banane b) {
                clone.ajouterEntite(new Banane(b.getPosx(), b.getPosy()));
            } else if (e instanceof Piege p) {
                clone.ajouterEntite(new Piege(p.getPosx(), p.getPosy()));
            } else if (e instanceof Gorille g) {
                Gorille gorille = new Gorille(g.getPosx(), g.getPosy());
                gorille.setSkin(g.getSkin());
                clone.ajouterEntite(gorille);
            }
        }
        return clone;
    }


    public void handleRejouer(ActionEvent actionEvent) throws IOException {
        Partie nouvellePartie = new Partie();
        nouvellePartie.setPlateau(clonerPlateau(plateauInitial));

        for (ENTITE e : nouvellePartie.getPlateau().getContenu()) {
            if (e instanceof Gorille g) {
                nouvellePartie.setGorille(g);
                break;
            }
        }

        nouvellePartie.demarrerPartie();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        Parent root = loader.load();

        GameView gameView = loader.getController();
        gameView.setPartie(nouvellePartie);

        Scene scene = new Scene(root);
        gameView.initialiserClavier(scene);

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        root.requestFocus();
        stage.show();
    }

    public void handleRetourAccueil(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
