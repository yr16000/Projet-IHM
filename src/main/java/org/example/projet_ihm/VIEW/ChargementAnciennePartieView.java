package org.example.projet_ihm.VIEW;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.projet_ihm.CONTROLLER.GameController;
import org.example.projet_ihm.CONTROLLER.MenuController;
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.Partie;
import org.example.projet_ihm.UTILS.SauvegardeManager;

import java.io.File;
import java.io.IOException;

public class ChargementAnciennePartieView {

    private final int NB_COLONNES = 12;
    private final int NB_LIGNES = 8;
    private final int TAILLE_CASE = 70;
    private MenuController menuController = new MenuController();

    @FXML
    private VBox vboxSauvegardes;

    @FXML
    public void initialize() {
        File dossier = new File("saves");
        if (!dossier.exists()) {
            dossier.mkdirs();
            return;
        }

        File[] fichiers = dossier.listFiles();
        if (fichiers == null) {
            System.out.println("ERREUR : listFiles() a retourné null !");
            return;
        }
        if (fichiers == null) return;

        for (File fichier : fichiers) {
            Button bouton = new Button(fichier.getName());
            bouton.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 10;");
            bouton.setPrefWidth(400);
            bouton.setPrefHeight(50);
            System.out.println("vboxSauvegardes == null ? " + (vboxSauvegardes == null));
            bouton.setOnAction(e -> {
                System.out.println("Clic sur : " + fichier.getName());
                try {
                    chargerPartie(fichier, e);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });

            vboxSauvegardes.getChildren().add(bouton);
        }
    }


    private void chargerPartie(File fichier, ActionEvent actionEvent) throws IOException {
        // Charger la partie sauvegardée depuis le fichier JSON
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        Parent root = loader.load();
        Partie partie = SauvegardeManager.charger(fichier.getPath());
        partie.getPlateau().retirerEntite(partie.getGorille());
        partie.setGorille(null);


//        // Charger la vue FXML du jeu
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
//        Parent root = loader.load();
//
//        // Récupérer le contrôleur GameView (lié à Game.fxml)
//        GameView gameView = loader.getController();
//
//        // Passer la partie chargée au contrôleur
//        gameView.setPartie(partie);
//        partie.demarrerPartie(); // Redémarre le timer de la partie
//
//        // Créer et afficher la scène du jeu
//        Scene scene = new Scene(root);
//
//        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
//        gameView.initialiserClavier(scene);
//        stage.setScene(scene);
//        scene.getRoot().requestFocus();
//        stage.show();
        menuController.setPartie(partie);
        menuController.setPlateau(partie.getPlateau());

        SelectionSkinView selectionSkinView = loader.getController();
        selectionSkinView.setPartie(partie);
        ManagerView.changerScene(actionEvent,root);
    }



    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
