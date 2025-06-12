package org.example.projet_ihm.CONTROLLER;

import org.example.projet_ihm.MODEL.Humain;
import org.example.projet_ihm.MODEL.Partie;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.util.Duration;

import static org.example.projet_ihm.MODEL.Humain.attaqueHumains;

public class GameController extends SuperController {
    private Timeline boucleJeu;
    public void initialiserClavier(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() - 1, partie.getPlateau());
                case DOWN -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() + 1, partie.getPlateau());
                case LEFT -> partie.getGorille().deplacer(partie.getGorille().getPosx() - 1, partie.getGorille().getPosy(), partie.getPlateau());
                case RIGHT -> partie.getGorille().deplacer(partie.getGorille().getPosx() + 1, partie.getGorille().getPosy(), partie.getPlateau());
                case SPACE -> partie.getGorille().attaque(partie.getPlateau());
            }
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
