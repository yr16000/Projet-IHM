package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.Partie;

import java.io.IOException;

public class SauvegardePartieView {

    @FXML private TextField champNomSauvegarde;
    private final PauseController controller = new PauseController();

    public void setPartie(Partie partie) {
        controller.setPartie(partie);
    }

    public void handleConfirmer(ActionEvent actionEvent) throws IOException {
        String nom = champNomSauvegarde.getText();
        controller.sauvegarder(nom);
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleAnnuler(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Pause.fxml"));
        Parent root = loader.load();

        PauseView pauseView = loader.getController();
        pauseView.setPartie(controller.getPartie());
        ManagerView.changerScene(actionEvent,root);
    }
}
