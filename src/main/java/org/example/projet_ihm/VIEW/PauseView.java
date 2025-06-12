package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.Partie;

import java.io.IOException;

public class PauseView {
    private final PauseController controller = new PauseController();

    public void setPartie(Partie partie) {
        controller.setPartie(partie);
    }

    public void handleReprendre(ActionEvent actionEvent) throws IOException {
        controller.reprendre();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        Parent root = loader.load();
        GameView gameView = loader.getController();
        gameView.setPartie(controller.getPartie());
        Scene scene = new Scene(root);
        gameView.initialiserClavier(scene);

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        scene.getRoot().requestFocus();
        stage.show();
    }

    public void handleSauvegarder(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Sauvegarde.fxml"));
        Parent root = loader.load();
        SauvegardePartieView sauvegardePartieView = loader.getController();
        sauvegardePartieView.setPartie(controller.getPartie());
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleQuitter(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
