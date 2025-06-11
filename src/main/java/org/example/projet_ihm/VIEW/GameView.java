package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.projet_ihm.CONTROLLER.GameController;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.Partie;

import java.io.IOException;

public class GameView {
    private final GameController controller = new GameController();

    public void setPartie(Partie partie) {
        ManagerView.initialiserController(controller, partie);
    }

    public void handleParametres(ActionEvent actionEvent) throws IOException {
        controller.pause();
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/Pause.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
