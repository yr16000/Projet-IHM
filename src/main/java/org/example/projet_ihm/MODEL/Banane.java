package org.example.projet_ihm.MODEL;

public class Banane extends ENTITE {
    private final int nbPvAjoute=3;

    public Banane(int x, int y) {
        super(x, y);
    }
    public void ajoutePvBanane(Gorille gorille){
        gorille.ajouterPV(nbPvAjoute);
        mort=true;
    }
}
