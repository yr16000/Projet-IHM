package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.*;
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

    @FXML public ImageView resultatSkin;
    @FXML public ImageView imageCorps;
    @FXML public ImageView imageTete;

    private int indexTete = 0;
    private int indexCorps = 0;

    public void initialize() {
        mettreAJourImages();
    }


    public void setPartie(Partie partie) {
        controller.setPartie(partie);
        controller.setPlateau(partie.getPlateau());
    }

    public void handleRetour(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        Parent root = loader.load();

        ChoixMapView choixMapView = loader.getController();
        choixMapView.setPartie(controller.getPartie());
        controller.setPlateau(controller.getPlateau());

        ManagerView.changerScene(actionEvent,root);
    }

    @FXML
    private void handleChangerTeteGauche() {
        indexTete = (indexTete - 1 + 3) % 3;
        mettreAJourImages();
    }

    @FXML
    private void handleChangerTeteDroite() {
        indexTete = (indexTete + 1) % 3;
        mettreAJourImages();
    }

    @FXML
    private void handleChangerCorpsGauche() {
        indexCorps = (indexCorps - 1 + 2) % 2;
        mettreAJourImages();
    }

    @FXML
    private void handleChangerCorpsDroite() {
        indexCorps = (indexCorps + 1) % 2;
        mettreAJourImages();
    }

    private void mettreAJourImages() {
        int teteFichier = indexTete + 1;
        int corpsFichier = indexCorps + 1;

        String cheminTete = "/images/gorille_tete" + teteFichier + ".png";
        String cheminCorps = "/images/gorille_corps" + corpsFichier + ".png";

        int numeroSkin = indexTete + indexCorps * 3 + 1;
        String cheminSkin = "/images/gorille_skin" + numeroSkin + ".png";

        imageTete.setImage(new Image(getClass().getResourceAsStream(cheminTete)));
        imageCorps.setImage(new Image(getClass().getResourceAsStream(cheminCorps)));
        resultatSkin.setImage(new Image(getClass().getResourceAsStream(cheminSkin)));
    }

    public void handleCommencerPartie(ActionEvent actionEvent) throws IOException{
        int numeroSkin = indexTete + indexCorps * 3 + 1;
        String skinString = "/images/gorille_skin" + numeroSkin + ".png";

        if (!(controller.getPartie().getGorille() == null)) {
            controller.getPlateau().retirerEntite(controller.getPartie().getGorille());
            controller.getPartie().setGorille(null);
        }

        Gorille gorille=new Gorille(5,3);
        gorille.setSkin(skinString);
        controller.getPlateau().ajouterEntite(gorille);
        controller.getPartie().setGorille(gorille);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        Parent root = loader.load();

        GameView gameView = loader.getController();
        gameView.setPartie(controller.getPartie());
        controller.getPartie().demarrerPartie();

        Scene scene = new Scene(root);
        gameView.initialiserClavier(scene);

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        scene.getRoot().requestFocus();
        stage.show();
    }
}
