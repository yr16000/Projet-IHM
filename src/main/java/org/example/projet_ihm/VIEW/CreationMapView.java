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





    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleSauvegarder(ActionEvent actionEvent) {
    }
}
