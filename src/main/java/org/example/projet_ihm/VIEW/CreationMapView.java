package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.image.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.MODEL.*;

import java.io.IOException;

public class CreationMapView {
    @FXML private ImageView imageHumain;
    @FXML private ImageView imageBanane;
    @FXML private ImageView imagePiege;
    @FXML private GridPane plateauGrille;



    public void initialize() {
        remplirPalette();

    }

    private void remplirPalette() {
        imageHumain.setImage(new Image(getClass().getResourceAsStream("/images/1humain.png")));
        imageBanane.setImage(new Image(getClass().getResourceAsStream("/images/banane.png")));
        imagePiege.setImage(new Image(getClass().getResourceAsStream("/images/piege.png")));
    }





    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleSauvegarder(ActionEvent actionEvent) {
    }
}
