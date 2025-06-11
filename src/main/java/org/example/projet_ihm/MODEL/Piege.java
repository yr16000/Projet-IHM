package org.example.projet_ihm.MODEL;

public class Piege extends ENTITE{
    private final int nbPvRetire=3;

    public Piege(int x, int y){
        super(x,y);
    }

    public void declenchePiege(Gorille gorille){
        gorille.retirerPV(nbPvRetire);
    }
}
