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
import org.example.projet_ihm.CONTROLLER.PauseController;
import org.example.projet_ihm.MODEL.Partie;
import org.example.projet_ihm.UTILS.SauvegardeManager;

import java.io.File;
import java.io.IOException;

public class ChargementAnciennePartieView {

    private GameController controller = new GameController();
    private final int NB_COLONNES = 12;
    private final int NB_LIGNES = 8;
    private final int TAILLE_CASE = 70;

    @FXML
    private VBox vboxSauvegardes;

    @FXML
    public void initialize() {
        File dossier = new File("saves");
        if (!dossier.exists()) {
            dossier.mkdirs();
            return;
        }
        System.out.println("Initialisation ChargementAnciennePartieView");
        System.out.println("Contenu du dossier saves :");
        File[] fichiers = dossier.listFiles((dir, name) -> name.endsWith(".json"));
        if (fichiers == null) return;

        for (File fichier : fichiers) {
            Button bouton = new Button(fichier.getName());
            bouton.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 10;");
            bouton.setPrefWidth(400);
            bouton.setPrefHeight(50);

            bouton.setOnAction(e -> {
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
        Partie partie = SauvegardeManager.charger(fichier.getPath());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Game.fxml"));
        Parent root = loader.load();

        GameController controller = loader.getController();

        // Génération de la grille
        GridPane grille = new GridPane();
        for (int row = 0; row < NB_LIGNES; row++) {
            for (int col = 0; col < NB_COLONNES; col++) {
                StackPane cellule = new StackPane();
                cellule.setPrefSize(TAILLE_CASE, TAILLE_CASE);
                cellule.setStyle("-fx-border-color: black; -fx-background-color: transparent;");
                grille.add(cellule, col, row);
            }
        }

        controller.setGrille(grille);
        controller.setPartie(partie);
        controller.initialiserGrille();
        controller.actualiserPlateau();
        controller.start();

        Scene scene = new Scene(root);
        controller.initialiserClavier(scene);

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
        root.requestFocus();
    }


    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/accueil.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }
}
