package org.example.projet_ihm.MODEL;

import java.util.List;

public class Humain extends ENTITE{
    private int pv=1;
    private final int atk=1;

    public Humain(int x, int y){
        super(x,y);
    }
    public void retirerPV(int nbPvRetire){
        if (pv - nbPvRetire <= 0) {
            pv=0;
            mort=true;
        } else {
            pv-=nbPvRetire;
        }
    }
    public void attaqueSimple(Gorille gorille){
        int dx = Math.abs(x - gorille.getPosx());
        int dy = Math.abs(y - gorille.getPosy());

        if ((dx == 1 && dy == 0) || (dx == 0 && dy == 1)) {
            gorille.retirerPV(atk);
        }
    }
    public static void attaqueHumains(Plateau plateau,Gorille gorille){
        List<ENTITE> e=plateau.getContenu();
        for(ENTITE i:e){
            if(i.getClass()== Humain.class){
                ((Humain)i).attaqueSimple(gorille);
            }
        }
    }
}
