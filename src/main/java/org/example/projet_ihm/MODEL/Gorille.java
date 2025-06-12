package org.example.projet_ihm.MODEL;

import java.util.List;

public class Gorille extends ENTITE{
    private int pv;
    private final int atk=1;
    private SkinGorille skin;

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

    public SkinGorille getSkin() {
        return skin;
    }

    public void setSkin(SkinGorille skin) {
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

//    public void attaqueSimple(Humain humain){
//        if(Math.abs(x-humain.getPosx())<=1 && Math.abs(y-humain.getPosy())<=1){
//            humain.retirerPV(atk);
//        }
//    }

    public void attaque(Plateau plateau){
        List<ENTITE> e=plateau.getContenu();
        for(ENTITE i:e){
            if(i.getClass()== Humain.class){
                if(Math.abs(x-i.getPosx())<=1 && Math.abs(y-i.getPosy())<=1){
                    ((Humain)i).retirerPV(atk);
                    if(i.mort){
                        e.remove(i);
                    }
                }
                return;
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
                    break;
                }
                else if (i.getClass()== Piege.class) {
                    ((Piege) i).declenchePiege(this);
                    break;
                }
            }
        }
        this.x=x;
        this.y=y;
    }
}
