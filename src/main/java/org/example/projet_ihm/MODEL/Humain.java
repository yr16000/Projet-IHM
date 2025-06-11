package org.example.projet_ihm.MODEL;

public class Humain extends ENTITE{
    private int pv=1;
    private final int atk=1;

    public Humain(int x, int y, int pv){
        super(x,y);
    }
    public void retirerPV(int nbPvRetire){
        if (pv + nbPvRetire <= 0) {
            pv=0;
            mort=true;
        } else {
            pv-=nbPvRetire;
        }
    }
    public void attaque(Gorille gorille){
        if(Math.abs(x-gorille.getPosx())==1 || Math.abs(y-gorille.getPosy())==1){
            gorille.retirerPV(atk);
        }
    }
}
