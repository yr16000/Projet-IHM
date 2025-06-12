package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;

public class ChoixMapView {
    @FXML
    private GridPane plateauGrille;
    private MenuController menuController = new MenuController();

    public void initialize() {

        Plateau plateau = new Plateau();
        plateau.ajouterEntite(new Humain(1,2));
        plateau.ajouterEntite(new Banane(4,3));
        plateau.ajouterEntite(new Piege(5,1));


        menuController.setGrille(plateauGrille);
        menuController.setPlateau(plateau);


        menuController.afficherPlateau();
    }


    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleGenererMap(ActionEvent actionEvent) {
    }

    public void handleCreerMap(ActionEvent actionEvent) throws IOException{
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/CreationMap.fxml"));
            ManagerView.changerScene(actionEvent, root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleFlecheGauche(ActionEvent actionEvent) {
    }

    public void handleFlecheDroite(ActionEvent actionEvent) {
    }

    public void handleContinuer(ActionEvent actionEvent) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
