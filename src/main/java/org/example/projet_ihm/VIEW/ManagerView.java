package org.example.projet_ihm.VIEW;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.CONTROLLER.SuperController;
import org.example.projet_ihm.MODEL.Partie;

public class ManagerView {
    public static void changerScene(ActionEvent event, Parent root) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene newScene = new Scene(root, stage.getWidth(), stage.getHeight());
        stage.setScene(newScene);
        stage.show();
    }

    public static void initialiserController(SuperController controller, Partie partie) {
        controller.setPartie(partie);
    }

}
