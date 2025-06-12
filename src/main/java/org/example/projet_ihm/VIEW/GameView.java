package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.GridPane;
import org.example.projet_ihm.CONTROLLER.GameController;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;

public class GameView {
    private final GameController controller = new GameController();
    public ProgressBar barreVie;
    @FXML
    private GridPane plateauGrille;
    private Plateau plateauInitial;

    public Plateau getPlateauInitial() {
        return plateauInitial;
    }



    public void setPartie(Partie partie) {
        controller.setPartie(partie);
        controller.setGridPlateau(plateauGrille);
        controller.setGameView(this);
        this.plateauInitial = clonerPlateau(partie.getPlateau());
        controller.setCallbackMaj(() -> controller.actualiserPlateau());
        controller.lancerBoucleJeu();
        controller.initialiserGrille();
        controller.actualiserPlateau();


        mettreAJourBarreVie(partie.getGorille().getPv());
    }


    public void initialiserClavier(Scene scene) {
        controller.initialiserClavier(scene);
    }

    public void mettreAJourBarreVie(int pv) {
        double progress = Math.max(0.0, Math.min(1.0, pv / 100.0));
        barreVie.setProgress(progress);
        barreVie.setStyle("");

        String couleur;
        if (pv > 60) {
            couleur = "green";
        } else if (pv > 30) {
            couleur = "orange";
        } else {
            couleur = "red";
        }

        barreVie.setStyle("-fx-accent: " + couleur + ";");
    }


    public void handleParametres(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Pause.fxml"));
        Parent root = loader.load();

        PauseView pauseView = loader.getController();
        pauseView.setPartie(controller.getPartie());
        ManagerView.changerScene(actionEvent,root);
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
}
