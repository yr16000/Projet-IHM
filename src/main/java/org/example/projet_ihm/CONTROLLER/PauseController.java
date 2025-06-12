package org.example.projet_ihm.CONTROLLER;

import org.example.projet_ihm.MODEL.Partie;
import org.example.projet_ihm.UTILS.SauvegardeManager;

public class PauseController extends SuperController {

    /**
     * Met en pause la partie (arrête le temps de jeu).
     */
    public void pause() {
        if (partie != null) {
            partie.mettreEnPause();
        }
    }

    /**
     * Reprend la partie (reprend le timer de jeu).
     */
    public void reprendre() {
        if (partie != null) {
            partie.reprendre();
        }
    }

    /**
     * Sauvegarde la partie avec un nom donné.
     */
    public void sauvegarder(String nomFichier) {
        if (partie != null && nomFichier != null && !nomFichier.isEmpty()) {
            SauvegardeManager.sauvegarderPartie(partie,"saves/"+ nomFichier);
        }
    }

    /**
     * Donne le temps de jeu actuel en millisecondes.
     */
    public long getTempsEcoule() {
        return (partie != null) ? partie.getTempsEcoule() : 0;
    }
}
