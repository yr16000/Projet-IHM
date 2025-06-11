package org.example.projet_ihm.CONTROLLER;

import org.example.projet_ihm.MODEL.Partie;

public class GameController extends SuperController {

    public void pause() {
        if (partie != null) {
            partie.mettreEnPause();
        }
    }

}
