package org.example.projet_ihm.CONTROLLER;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.projet_ihm.MODEL.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.util.Duration;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import org.example.projet_ihm.VIEW.GameOverView;
import org.example.projet_ihm.VIEW.GameView;
import org.example.projet_ihm.VIEW.WinView;

import java.io.IOException;

import static org.example.projet_ihm.MODEL.Humain.attaqueHumains;

public class GameController extends SuperController {
    private Timeline boucleJeu;
    private Runnable callbackMaj;
    private GridPane gridPlateau;

    private GameView gameView;

    public void setGameView(GameView gameView) {
        this.gameView = gameView;
    }


    public void setCallbackMaj(Runnable callbackMaj) {
        this.callbackMaj = callbackMaj;
    }

    public void setGridPlateau(GridPane gridPlateau) {
        this.gridPlateau = gridPlateau;
    }

    public void initialiserGrille() {
        gridPlateau.getChildren().clear();
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 12; x++) {
                StackPane cellule = new StackPane();
                cellule.setPrefSize(70, 70);
                cellule.setStyle("-fx-border-color: black;");
                gridPlateau.add(cellule, x, y);
            }
        }
    }

    public void actualiserPlateau() {
        if (gridPlateau == null || partie == null) {
            System.out.println("Plateau pas affiché");
            return;
        }
        System.out.println("Actualisation plateau - Gorille position: "
                + partie.getGorille().getPosx() + ", " + partie.getGorille().getPosy());
        for (javafx.scene.Node node : gridPlateau.getChildren()) {
            if (node instanceof StackPane cellule) {
                cellule.getChildren().removeIf(n -> n instanceof ImageView || n instanceof Label);
            }
        }

        for (ENTITE e : partie.getPlateau().getContenu()) {
            StackPane cellule = getCellule(e.getPosx(), e.getPosy());
            if (cellule == null) continue;

            if (e instanceof Humain) {
                long nbHumains = cellule.getChildren().stream().filter(n -> "humain".equals(n.getUserData())).count();
                if (nbHumains >= 10) continue;

                ImageView img = new ImageView(new Image(getClass().getResourceAsStream("/images/1humain.png")));
                img.setUserData("humain");
                img.setFitWidth(50);
                img.setFitHeight(50);

                double spacing = 18;
                double offsetX = -1.5 * spacing;
                double offsetY = -spacing + 5;

                int i = (int) nbHumains;
                int col = (i < 2) ? 1 + i : (i - 2) % 4;
                int row = (i < 2) ? 0 : 1 + (i - 2) / 4;

                img.setTranslateX(offsetX + col * spacing);
                img.setTranslateY(offsetY + row * spacing);
                cellule.getChildren().add(img);

                cellule.getChildren().removeIf(n -> n instanceof Label);
                if (i + 1 > 1) {
                    Label label = new Label("x" + (i + 1));
                    label.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white; -fx-background-color: black; -fx-background-radius: 5px; -fx-padding: 2px 4px;");
                    label.setTranslateX(35);
                    label.setTranslateY(-35);
                    cellule.getChildren().add(label);
                }

            } else {
                String imagePath = null;
                if (e instanceof Gorille g) {
                    imagePath = g.getSkin();
                } else if (e instanceof Banane) {
                    imagePath = "/images/banane.png";
                } else if (e instanceof Piege) {
                    imagePath = "/images/piege.png";
                }

                if (imagePath != null) {
                    try {
                        ImageView img = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
                        img.setFitWidth(90);
                        img.setFitHeight(90);
                        cellule.getChildren().add(img);
                    } catch (Exception ex) {
                        System.out.println("Image non trouvée : " + imagePath);
                    }
                }
            }
        }
    }

    private StackPane getCellule(int x, int y) {
        for (javafx.scene.Node node : gridPlateau.getChildren()) {
            Integer colIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);
            if (colIndex != null && rowIndex != null && colIndex == x && rowIndex == y) {
                if (node instanceof StackPane sp) {
                    return sp;
                }
            }
        }
        System.out.println("Cellule introuvable pour x=" + x + " y=" + y);
        return null;
    }

    public void initialiserClavier(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() - 1, partie.getPlateau());
                case DOWN -> partie.getGorille().deplacer(partie.getGorille().getPosx(), partie.getGorille().getPosy() + 1, partie.getPlateau());
                case LEFT -> partie.getGorille().deplacer(partie.getGorille().getPosx() - 1, partie.getGorille().getPosy(), partie.getPlateau());
                case RIGHT -> partie.getGorille().deplacer(partie.getGorille().getPosx() + 1, partie.getGorille().getPosy(), partie.getPlateau());
                case SPACE -> partie.getGorille().attaque(partie.getPlateau());
            }
            if (callbackMaj != null) callbackMaj.run();
        });
    }

    public void lancerBoucleJeu() {
        boucleJeu = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (partie == null || partie.getGorille() == null) return;

            try {
                if (partie.verifierVictoire()) {
                    boucleJeu.stop();
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/Win.fxml"));
                    Parent root = loader.load();

                    WinView controller = loader.getController();
                    controller.setTempsEcoule(partie.getTempsEcoule());
                    controller.setPlateauInitial(clonerPlateau(gameView.getPlateauInitial()));

                    Stage stage = (Stage) gridPlateau.getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.show();
                    return;
                }

                if (partie.verifierDefaite()) {
                    boucleJeu.stop();
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/projet_ihm/GameOver.fxml"));
                    Parent root = loader.load();

                    GameOverView controller = loader.getController();
                    controller.setNombreHumainsTues(partie.getPlateau());
                    controller.setPlateauInitial(clonerPlateau(gameView.getPlateauInitial()));

                    Stage stage = (Stage) gridPlateau.getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.show();
                    return;
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }

            attaqueHumains(partie.getPlateau(), partie.getGorille());

            if (gameView != null && partie != null && partie.getGorille() != null) {
                gameView.mettreAJourBarreVie(partie.getGorille().getPv());
            }
            if (callbackMaj != null) callbackMaj.run();
        }));
        boucleJeu.setCycleCount(Timeline.INDEFINITE);
        boucleJeu.play();
    }


    public void pause() {
        if (partie != null) {
            partie.mettreEnPause();
        }
    }

    public void setGrille(GridPane plateauGrille) {
        gridPlateau=plateauGrille;
    }
    public void start() {
        boucleJeu.play();
    }
    private Plateau clonerPlateau(Plateau original) {
        Plateau clone = new Plateau();
        for (ENTITE e : original.getContenu()) {
            if (e instanceof Humain h) {
                clone.ajouterEntite(new Humain(h.getPosx(), h.getPosy()));
            } else if (e instanceof Banane b) {
                clone.ajouterEntite(new Banane(b.getPosx(), b.getPosy()));
            } else if (e instanceof Piege p) {
                clone.ajouterEntite(new Piege(p.getPosx(), p.getPosy()));
            } else if (e instanceof Gorille g) {
                Gorille gorille = new Gorille(g.getPosx(), g.getPosy());
                gorille.setSkin(g.getSkin());
                clone.ajouterEntite(gorille);
            }
        }
        return clone;
    }

}
