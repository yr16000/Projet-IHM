package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ChoixMapView {
    @FXML
    private GridPane plateauGrille;

    private MenuController menuController = new MenuController();
    private final int NB_COLONNES = 12;
    private final int NB_LIGNES = 8;
    private final int TAILLE_CASE = 70;

    private List<Plateau> cartes = new ArrayList<>();
    private int indexMapCourante = 0;

    public void initialize() {
        genererGrille();
        initialiserCartes();
        afficherCarteCourante();
    }

    //cartes par défaut
    private void initialiserCartes() {
        // CARTE 1
        Plateau carte1 = new Plateau();
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Humain(1,2));
        carte1.ajouterEntite(new Banane(4,3));
        carte1.ajouterEntite(new Piege(5,1));
        carte1.ajouterEntite(new Humain(6,2));
        carte1.ajouterEntite(new Humain(6,2));
        carte1.ajouterEntite(new Humain(6,2));
        carte1.ajouterEntite(new Humain(6,2));
        carte1.ajouterEntite(new Humain(6,2));
        cartes.add(carte1);

        // CARTE 2
        Plateau carte2 = new Plateau();
        carte2.ajouterEntite(new Humain(0, 0));
        carte2.ajouterEntite(new Humain(1, 0));
        carte2.ajouterEntite(new Humain(2, 0));
        carte2.ajouterEntite(new Humain(3, 0));
        carte2.ajouterEntite(new Humain(4, 0));
        carte2.ajouterEntite(new Piege(2, 2));
        carte2.ajouterEntite(new Piege(2, 3));
        carte2.ajouterEntite(new Banane(0, 7));
        carte2.ajouterEntite(new Banane(11, 0));
        carte2.ajouterEntite(new Banane(6, 4));
        carte2.ajouterEntite(new Banane(5, 5));
        cartes.add(carte2);

        // Carte3
        Plateau carte3 = new Plateau();
        carte3.ajouterEntite(new Humain(1, 1));
        carte3.ajouterEntite(new Humain(2, 2));
        carte3.ajouterEntite(new Humain(3, 3));
        carte3.ajouterEntite(new Humain(4, 4));
        carte3.ajouterEntite(new Humain(5, 2));
        carte3.ajouterEntite(new Humain(6, 1));
        carte3.ajouterEntite(new Piege(3, 1));
        carte3.ajouterEntite(new Piege(7, 3));
        carte3.ajouterEntite(new Banane(4, 5));
        carte3.ajouterEntite(new Banane(6, 6));
        cartes.add(carte3);
    }

    private void afficherCarteCourante() {
        genererGrille();
        Plateau plateau = cartes.get(indexMapCourante);
        menuController.setPlateau(plateau);
        menuController.setGrille(plateauGrille);
        menuController.afficherPlateau();
    }

    private void genererGrille() {
        plateauGrille.getChildren().clear();
        for (int row = 0; row < NB_LIGNES; row++) {
            for (int col = 0; col < NB_COLONNES; col++) {
                StackPane cellule = new StackPane();
                cellule.setPrefSize(TAILLE_CASE, TAILLE_CASE);
                cellule.setStyle("-fx-border-color: black; -fx-background-color: transparent;");
                plateauGrille.add(cellule, col, row);
            }
        }
    }

    public void handleFlecheGauche(ActionEvent actionEvent) {
        if (indexMapCourante > 0) {
            indexMapCourante--;
            afficherCarteCourante();
        }
    }

    public void handleFlecheDroite(ActionEvent actionEvent) {
        if (indexMapCourante < cartes.size() - 1) {
            indexMapCourante++;
            afficherCarteCourante();
        }
    }

    public void handleContinuer(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        Parent root = loader.load();

        Partie partie = new Partie();
        partie.setPlateau(menuController.getPlateau());
        menuController.setPartie(partie);

        SelectionSkinView selectionSkinView = loader.getController();
        selectionSkinView.setPartie(partie);
        ManagerView.changerScene(actionEvent, root);
    }

    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent, root);
    }

    public void handleGenererMap(ActionEvent actionEvent) {
        genererGrille();
        menuController.genererPlateauAleatoire();
        menuController.setGrille(plateauGrille);
        menuController.afficherPlateau();
    }

    public void handleCreerMap(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/CreationMap.fxml"));
        ManagerView.changerScene(actionEvent, root);
    }

    public void setPartie(Partie partie) {
        menuController.setPartie(partie);
        menuController.setPlateau(partie.getPlateau());
    }
}
