package org.example.projet_ihm.CONTROLLER;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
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

        for (ENTITE entite : plateau.getContenu()) {
            afficherEntite(entite);
        }
    }

    public void afficherEntite(ENTITE entite) {
        int x = entite.getPosx(), y = entite.getPosy();
        StackPane cellule = getCellule(x, y);
        if (cellule == null) return;

        if (entite instanceof Humain) {
            long nbHumains = cellule.getChildren().stream()
                    .filter(n -> "humain".equals(n.getUserData()))
                    .count();
            if (nbHumains >= 10) return;

            ImageView img = new ImageView(new Image(getClass().getResourceAsStream("/images/1humain.png")));
            img.setUserData("humain");
            img.setFitWidth(30);
            img.setFitHeight(30);

            double spacing = 18;
            double offsetX = -1.5 * spacing;
            double offsetY = -spacing + 5;

            int i = (int) nbHumains;
            int col = (i < 2) ? 1 + i : (i - 2) % 4;
            int row = (i < 2) ? 0 : 1 + (i - 2) / 4;

            img.setTranslateX(offsetX + col * spacing);
            img.setTranslateY(offsetY + row * spacing);
            cellule.getChildren().add(img);

            cellule.getChildren().removeIf(n -> n instanceof Label);
            if (i + 1 > 1) {
                Label label = new Label("x" + (i + 1));
                label.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white; -fx-background-color: black; -fx-background-radius: 5px; -fx-padding: 2px 4px;");
                label.setTranslateX(25);
                label.setTranslateY(-25);
                cellule.getChildren().add(label);
            }

        } else {
            Image image = null;
            String tag = null;

            if (entite instanceof Banane) {
                image = new Image(getClass().getResourceAsStream("/images/banane.png"));
                tag = "banane";
            } else if (entite instanceof Piege) {
                image = new Image(getClass().getResourceAsStream("/images/piege.png"));
                tag = "piege";
            }

            if (image != null) {
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(70);
                imageView.setFitHeight(70);
                imageView.setUserData(tag);
                cellule.getChildren().add(imageView);
            }
        }
    }


    private StackPane getCellule(int x, int y) {
        for (javafx.scene.Node node : grille.getChildren()) {
            Integer colIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);

            if (colIndex != null && rowIndex != null &&
                    colIndex == x && rowIndex == y &&
                    node instanceof StackPane cellule) {
                return cellule;
            }
        }
        return null;
    }
}