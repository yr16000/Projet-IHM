package org.example.projet_ihm.MODEL;

import java.util.ArrayList;
import java.util.List;

public class Plateau {

    private List<ENTITE> contenu ;

    public Plateau(){
        this.contenu= new ArrayList<>();
    }

    public List<ENTITE> getContenu() {
        return contenu;
    }

    public void ajouterEntite(ENTITE e) {
        contenu.add(e);
    }


}
