package org.example.projet_ihm.CONTROLLER;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import org.example.projet_ihm.MODEL.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.util.Duration;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import static org.example.projet_ihm.MODEL.Humain.attaqueHumains;

public class GameController extends SuperController {
    private Timeline boucleJeu;
    private Runnable callbackMaj;
    @FXML
    private GridPane gridPlateau;
    @FXML private ImageView imageHumain;
    @FXML private ImageView imageBanane;
    @FXML private ImageView imagePiege;

    public void setCallbackMaj(Runnable callbackMaj) {
        this.callbackMaj = callbackMaj;
    }
    public void setGridPlateau(GridPane gridPlateau) {
        this.gridPlateau = gridPlateau;
    }

    public void actualiserPlateau() {
        if (gridPlateau == null || partie == null){
            System.out.println("Plateau pas affiché");
            return;
        }

        gridPlateau.getChildren().removeIf(node -> node instanceof ImageView);

        for (ENTITE e : partie.getPlateau().getContenu()) {

            ImageView imageView = new ImageView();
            imageView.setFitWidth(60);
            imageView.setFitHeight(60);

            String imagePath = null;

            if (e instanceof Gorille g) {
                imagePath = g.getSkin();
            } else if (e instanceof Humain) {
                imagePath = "/images/1humain.png";
            } else if (e instanceof Banane) {
                imagePath = "/images/banane.png";
            } else if (e instanceof Piege) {
                imagePath = "/images/piege.png";
            }

            try {
                Image image = new Image(getClass().getResourceAsStream(imagePath));
                imageView.setImage(image);
            } catch (Exception ex) {
                System.out.println("Image non trouvée : " + imagePath);
            }

            gridPlateau.add(imageView, e.getPosx(), e.getPosy());
        }
    }

    public void initialiserClavier(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() - 1, partie.getPlateau());
                case DOWN -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() + 1, partie.getPlateau());
                case LEFT -> partie.getGorille().deplacer(partie.getGorille().getPosx() - 1, partie.getGorille().getPosy(), partie.getPlateau());
                case RIGHT -> partie.getGorille().deplacer(partie.getGorille().getPosx() + 1, partie.getGorille().getPosy(), partie.getPlateau());
                case SPACE -> {
                    partie.getGorille().attaque(partie.getPlateau());if (callbackMaj != null) callbackMaj.run();
                }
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
            if (callbackMaj != null) callbackMaj.run();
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
