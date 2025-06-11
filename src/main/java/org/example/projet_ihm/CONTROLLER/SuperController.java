package org.example.projet_ihm.CONTROLLER;

import org.example.projet_ihm.MODEL.Partie;

public abstract class SuperController {
    protected Partie partie;

    public void setPartie(Partie partie) {
        this.partie = partie;
        this.partie.mettreEnPause();
    }


    public Partie getPartie() {
        return partie;
    }
}
