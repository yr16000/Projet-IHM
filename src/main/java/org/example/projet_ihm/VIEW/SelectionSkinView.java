package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.projet_ihm.CONTROLLER.GameController;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.MODEL.Gorille;
import org.example.projet_ihm.MODEL.Humain;
import org.example.projet_ihm.MODEL.Partie;
import org.example.projet_ihm.MODEL.Plateau;

import java.io.IOException;

public class SelectionSkinView {

    private final MenuController controller = new MenuController();

    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }

    public void handleChangerTeteGauche(ActionEvent actionEvent) {
    }

    public void handleChangerTeteDroite(ActionEvent actionEvent) {
    }

    public void handleChangerCorpsGauche(ActionEvent actionEvent) {
    }

    public void handleChangerCorpsDroite(ActionEvent actionEvent) {
    }

    public void handleCommencerPartie(ActionEvent actionEvent) throws IOException{
        Partie partie=new Partie();
        Plateau plateau=new Plateau();
        Gorille gorille=new Gorille(3,3);
        Humain humain=new Humain(0,0);
        plateau.ajouterEntite(gorille);
        plateau.ajouterEntite(humain);
        partie.setGorille(gorille);
        partie.setPlateau(plateau);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        Parent root = loader.load();

        GameView gameView = loader.getController();
        gameView.setPartie(partie);
        partie.demarrerPartie();

        Scene scene = new Scene(root);
        gameView.initialiserClavier(scene);

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        scene.getRoot().requestFocus();
        stage.show();
    }
}
