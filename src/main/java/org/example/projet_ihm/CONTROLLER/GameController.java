package org.example.projet_ihm.CONTROLLER;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import org.example.projet_ihm.MODEL.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.util.Duration;
import javafx.scene.control.Label;

import static org.example.projet_ihm.MODEL.Humain.attaqueHumains;

public class GameController extends SuperController {
    private Timeline boucleJeu;
    private Runnable callbackMaj;
    @FXML
    private GridPane gridPlateau;

    public void setCallbackMaj(Runnable callbackMaj) {
        this.callbackMaj = callbackMaj;
    }
    public void setGridPlateau(GridPane gridPlateau) {
        this.gridPlateau = gridPlateau;
    }

    public void actualiserPlateau() {
        if (gridPlateau == null || partie == null){
            System.out.println("🔁 Plateau pas affiché");
            return;
        }

        gridPlateau.getChildren();

        for (ENTITE e : partie.getPlateau().getContenu()) {
            if (e.getMort()) continue;

            Label label = new Label();

            if (e instanceof Gorille) label.setText("🦍");
            else if (e instanceof Humain) label.setText("🧍");
            else if (e instanceof Banane) label.setText("🍌");
            else if (e instanceof Piege) label.setText("💣");

            gridPlateau.add(label, e.getPosx(), e.getPosy());
        }
        System.out.println("🔁 Plateau affiché");
    }

    public void initialiserClavier(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() - 1, partie.getPlateau());
                case DOWN -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() + 1, partie.getPlateau());
                case LEFT -> partie.getGorille().deplacer(partie.getGorille().getPosx() - 1, partie.getGorille().getPosy(), partie.getPlateau());
                case RIGHT -> partie.getGorille().deplacer(partie.getGorille().getPosx() + 1, partie.getGorille().getPosy(), partie.getPlateau());
                case SPACE -> partie.getGorille().attaque(partie.getPlateau());
            }
            if (callbackMaj != null) callbackMaj.run();
        });
    }

    public void lancerBoucleJeu() {
        boucleJeu = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (partie == null || partie.getGorille() == null) return;
            if (partie.verifierVictoire()) {
                System.out.println("Victoire !");
                boucleJeu.stop();
                //passage screen victoire
            } else if (partie.verifierDefaite()) {
                System.out.println("Défaite !");
                boucleJeu.stop();
                //passage screen defaite
            }
            Humain.attaqueHumains(partie.getPlateau(), partie.getGorille());
        }));
        boucleJeu.setCycleCount(Timeline.INDEFINITE);
        boucleJeu.play();
    }

    public void pause() {
        if (partie != null) {
            partie.mettreEnPause();
        }
    }

}
