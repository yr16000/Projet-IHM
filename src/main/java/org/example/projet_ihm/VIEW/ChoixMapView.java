package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;

public class ChoixMapView {
    @FXML
    private GridPane plateauGrille;
    private MenuController menuController = new MenuController();
    private final int NB_COLONNES = 12;
    private final int NB_LIGNES = 8;
    private final int TAILLE_CASE = 70;

    public void initialize() {
        genererGrille();
        Plateau plateau = new Plateau();
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Banane(4,3));
        plateau.ajouterEntite(new Piege(5,1));
        plateau.ajouterEntite(new Humain(6,2));
        plateau.ajouterEntite(new Humain(6,2));
        plateau.ajouterEntite(new Humain(6,2));
        plateau.ajouterEntite(new Humain(6,2));
        plateau.ajouterEntite(new Humain(6,2));


        menuController.setGrille(plateauGrille);
        menuController.setPlateau(plateau);


        menuController.afficherPlateau();
    }

    public void setPartie(Partie partie) {
        menuController.setPartie(partie);
        menuController.setPlateau(partie.getPlateau());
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



    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleGenererMap(ActionEvent actionEvent) {
        genererGrille();
        menuController.genererPlateauAleatoire();
        menuController.setGrille(plateauGrille);
        menuController.afficherPlateau();

    }

    public void handleCreerMap(ActionEvent actionEvent) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/CreationMap.fxml"));
        ManagerView.changerScene(actionEvent, root);
    }

    public void handleFlecheGauche(ActionEvent actionEvent) {
    }

    public void handleFlecheDroite(ActionEvent actionEvent) {
    }

    public void handleContinuer(ActionEvent actionEvent) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        Parent root = loader.load();

        Partie partie=new Partie();
        partie.setPlateau(menuController.getPlateau());
        menuController.setPartie(partie);
        for (ENTITE e : menuController.getPlateau().getContenu()) {
            if (e instanceof Gorille) {
                partie.setGorille((Gorille) e);
                break;
            }
        }

        SelectionSkinView selectionSkinView = loader.getController();
        selectionSkinView.setPartie(partie);
        ManagerView.changerScene(actionEvent,root);
    }
}
