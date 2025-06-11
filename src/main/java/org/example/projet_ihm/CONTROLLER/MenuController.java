package org.example.projet_ihm.CONTROLLER;

import javafx.fxml.FXML;
import javafx.scene.image.*;
import javafx.scene.layout.GridPane;
import org.example.projet_ihm.MODEL.*;


public class MenuController extends SuperController {
    private GridPane grille;
    private Plateau plateau;

    public void setGrille(GridPane grille) {
        this.grille = grille;
    }

    public void setPlateau(Plateau plateau) {
        this.plateau = plateau;
    }

    public void afficherPlateau() {
        grille.getChildren();

        for (ENTITE entite : plateau.getContenu()) {
            afficherEntite(entite);
        }
    }

    public void afficherEntite(ENTITE entite) {
        int x = entite.getPosx();
        int y = entite.getPosy();

        ImageView imageView = new ImageView();

        if (entite instanceof Humain) {
            imageView.setImage(new Image(getClass().getResourceAsStream("/images/1humain.png")));
        } else if (entite instanceof Banane) {
            imageView.setImage(new Image(getClass().getResourceAsStream("/images/banane.png")));
        } else if (entite instanceof Piege) {
            imageView.setImage(new Image(getClass().getResourceAsStream("/images/piege.png")));
        }

        imageView.setFitWidth(70);
        imageView.setFitHeight(70);

        grille.add(imageView, x, y);
    }
}