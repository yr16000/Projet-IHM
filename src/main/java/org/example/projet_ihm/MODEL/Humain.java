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
        if(Math.abs(x-gorille.getPosx())==1 || Math.abs(y-gorille.getPosy())==1){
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
