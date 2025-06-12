package org.example.projet_ihm.MODEL;

import java.util.ArrayList;
import java.util.List;

public class Plateau {

    private List<ENTITE> contenu ;
    private final int maxX=11;
    private final int maxY=7;

    public Plateau(){
        this.contenu= new ArrayList<>();
    }

    public int getMaxX() {
        return maxX;
    }

    public int getMaxY() {
        return maxY;
    }

    public List<ENTITE> getContenu() {
        return contenu;
    }

    public void ajouterEntite(ENTITE e) {
        contenu.add(e);
    }

    public boolean verifierVictoire(){
        for(ENTITE i:contenu){
            if(i.getClass()== Humain.class){
                return false;
            }
        }
        return true;
    }

}
