package org.example.projet_ihm.MODEL;

import java.io.Serializable;
import java.util.List;

public class Partie implements Serializable {
    private static final long serialVersionUID = 1L;

    private Gorille gorille;
    private Plateau plateau;

    private long debutPartie;
    private long tempsEnPause;
    private long debutPause;
    private boolean enPause;

    // Setters
    public void setGorille(Gorille gorille) {
        this.gorille = gorille;
    }

    public void setPlateau(Plateau plateau) {
        this.plateau = plateau;
    }

    // Getters
    public Gorille getGorille() {
        return gorille;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    // Lancer la partie
    public void demarrerPartie() {
        this.debutPartie = System.currentTimeMillis();
        this.tempsEnPause = 0;
        this.debutPause = 0;
        this.enPause = false;
    }

    // Mettre en pause la partie
    public void mettreEnPause() {
        if (!enPause) {
            debutPause = System.currentTimeMillis();
            enPause = true;
        }
    }

    // Reprendre la partie
    public void reprendre() {
        if (enPause) {
            long pauseActuelle = System.currentTimeMillis() - debutPause;
            tempsEnPause += pauseActuelle;
            debutPause = 0;
            enPause = false;
        }
    }

    // Temps écoulé depuis le début
    public long getTempsEcoule() {
        if (enPause) {
            return debutPause - debutPartie - tempsEnPause;
        } else {
            return System.currentTimeMillis() - debutPartie - tempsEnPause;
        }
    }

    // Vérifie si tous les humains sont éliminés
    public boolean verifierVictoire() {
        List<ENTITE> e = plateau.getContenu();
        for (ENTITE i : e) {
            if (i instanceof Humain) {
                return false;
            }
        }
        return true;
    }

    // Vérifie si le gorille est mort
    public boolean verifierDefaite() {
        return gorille != null && gorille.mort;
    }
}
