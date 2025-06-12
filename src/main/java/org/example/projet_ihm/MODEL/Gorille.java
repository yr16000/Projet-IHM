package org.example.projet_ihm.MODEL;

import javax.swing.text.html.ImageView;
import java.util.ArrayList;
import java.util.List;

public class Gorille extends ENTITE{
    private int pv;
    private final int atk=1;
    private String skin;

    public Gorille(int x , int y){
        super(x,y);
        this.pv = 100;
    }

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public String getSkin() {
        return skin;
    }

    public void setSkin(String skin) {
        this.skin = skin;
    }

    public void ajouterPV(int nbPvAjoute){
        if (pv + nbPvAjoute >= 100) {
            pv=100;
        } else {
            pv+=nbPvAjoute;
        }
    }
    public void retirerPV(int nbPvRetire){
        if (pv + nbPvRetire <= 0) {
            pv=0;
            mort=true;
        } else {
            pv-=nbPvRetire;
        }
    }



    public void attaqueSimple(Humain humain){
        int dx = Math.abs(x - humain.getPosx());
        int dy = Math.abs(y - humain.getPosy());

        if((dx == 1 && dy == 0) || (dx == 0 && dy == 1)){
            humain.retirerPV(atk);
        }
    }

    public void attaque(Plateau plateau){
        List<ENTITE> e = new ArrayList<>(plateau.getContenu());  // pour éviter ConcurrentModificationException
        for (ENTITE i : e){
            if(i instanceof Humain humain){
                int dx = Math.abs(humain.getPosx() - this.x);
                int dy = Math.abs(humain.getPosy() - this.y);
                if ((dx == 1 && dy == 0) || (dx == 0 && dy == 1)) {
                    this.attaqueSimple(humain);
                    if (humain.mort) {
                        plateau.getContenu().remove(humain);
                    }
                    return; // attaque un seul humain
                }
            }
        }
    }

    public void deplacer(int x,int y,Plateau plateau){
        if(x>plateau.getMaxX() || x<0 || y>plateau.getMaxY() || y<0){
            return;
        }
        List<ENTITE> e=plateau.getContenu();
        for(ENTITE i:e){
            if(i.getPosx()==x && i.getPosy()==y){
                if(i.getClass()== Humain.class){
                    return;
                }
                if(i.getClass()== Banane.class){
                    ((Banane) i).ajoutePvBanane(this);
                    plateau.retirerEntite((Banane) i);
                    break;
                }
                else if (i.getClass()== Piege.class) {
                    ((Piege) i).declenchePiege(this);
                    plateau.retirerEntite((Piege) i);
                    break;
                }
            }
        }
        this.x=x;
        this.y=y;
    }
}
