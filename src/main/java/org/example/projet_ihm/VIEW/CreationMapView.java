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
    @FXML private GridPane plateauGrille;
    @FXML private ImageView imageHumain;
    @FXML private ImageView imageBanane;
    @FXML private ImageView imagePiege;


    private final MenuController menuController = new MenuController();

    private static final int NB_COLONNES = 12;
    private static final int NB_LIGNES = 8;
    private static final int TAILLE_CASE = 80;
    Plateau plateau = new Plateau();


    public void initialize() {
        menuController.setGrille(plateauGrille);
        menuController.setPlateau(plateau);

        remplirPalette();
        genererGrille();
    }

    private void remplirPalette() {
        imageHumain.setImage(new Image(getClass().getResourceAsStream("/images/1humain.png")));
        imageBanane.setImage(new Image(getClass().getResourceAsStream("/images/banane.png")));
        imagePiege.setImage(new Image(getClass().getResourceAsStream("/images/piege.png")));

        setupDragSource(imageHumain, "humain");
        setupDragSource(imageBanane, "banane");
        setupDragSource(imagePiege, "piege");
    }

    private void genererGrille() {
        for (int row = 0; row < NB_LIGNES; row++) {
            for (int col = 0; col < NB_COLONNES; col++) {
                StackPane cellule = new StackPane();
                cellule.setPrefSize(TAILLE_CASE, TAILLE_CASE);
                cellule.setStyle("-fx-border-color: black; -fx-background-color: transparent;");

                int finalCol = col;
                int finalRow = row;

                cellule.setOnDragOver(event -> {
                    if (event.getGestureSource() != cellule && event.getDragboard().hasString()) {
                        event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                    }
                    event.consume();
                });

                cellule.setOnDragDropped(event -> {
                    Dragboard db = event.getDragboard();
                    boolean success = false;
                    if (db.hasString()) {
                        String type = db.getString();
                        ENTITE entite = creerEntite(type, finalCol, finalRow);
                        if (entite != null) {
                            plateau.ajouterEntite(entite);
                            menuController.afficherEntite(entite);
                            success = true;
                        }
                    }
                    event.setDropCompleted(success);
                    event.consume();
                });

                plateauGrille.add(cellule, col, row);
            }
        }
    }

    private ENTITE creerEntite(String type, int x, int y) {
        return switch (type) {
            case "humain" -> new Humain(x, y);
            case "banane" -> new Banane(x, y);
            case "piege" -> new Piege(x, y);
            default -> null;
        };
    }

    private void setupDragSource(ImageView imageView, String type) {
        imageView.setOnDragDetected(event -> {
            Dragboard db = imageView.startDragAndDrop(TransferMode.ANY);
            ClipboardContent content = new ClipboardContent();
            content.putString(type);
            db.setContent(content);
            db.setDragView(imageView.getImage());
            event.consume();
        });
    }


    public void handleRetour(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/projet_ihm/ChoixMap.fxml"));
        ManagerView.changerScene(actionEvent,root);
    }



    public void handleContinuer(ActionEvent actionEvent) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/SelectionSkin.fxml"));
        Parent root = loader.load();

        Partie partie=new Partie();
        partie.setPlateau(menuController.getPlateau());
        menuController.setPartie(partie);

        SelectionSkinView selectionSkinView = loader.getController();
        selectionSkinView.setPartie(partie);
        ManagerView.changerScene(actionEvent,root);
    }
}
