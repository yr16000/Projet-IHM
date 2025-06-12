package org.example.projet_ihm.MODEL;

import java.sql.Time;
import java.util.List;

public class Partie {
    private Gorille gorille;
    private Plateau plateau;
    private long debutPartie;
    private long tempsEnPause;
    private long debutPause;
    private boolean enPause;

    public void setGorille(Gorille gorille) {
        this.gorille = gorille;
    }

    public void setPlateau(Plateau plateau) {
        this.plateau = plateau;
    }

    public Gorille getGorille() {
        return gorille;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public void demarrerPartie() {
        this.debutPartie = System.currentTimeMillis();
        this.tempsEnPause = 0;
        this.debutPause = 0;
        this.enPause = false;
    }

    public void mettreEnPause() {
        if (!enPause) {
            debutPause = System.currentTimeMillis();
            enPause = true;
        }
    }
    public void reprendre() {
        if (enPause) {
            long pauseActuelle = System.currentTimeMillis() - debutPause;
            tempsEnPause += pauseActuelle;
            debutPause = 0;
            enPause = false;
        }
    }

    public long getTempsEcoule() {
        if (enPause) {
            return debutPause - debutPartie - tempsEnPause;
        } else {
            return System.currentTimeMillis() - debutPartie - tempsEnPause;
        }
    }

    public boolean verifierVictoire(){
        List<ENTITE> e=plateau.getContenu();
        for(ENTITE i:e){
            if(i.getClass()== Humain.class){
                return false;
            }
        }
        return true;
    }
    public boolean verifierDefaite(){
        return gorille.mort;
    }
}
