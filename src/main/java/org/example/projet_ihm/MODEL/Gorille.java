package org.example.projet_ihm.MODEL;

public class Gorille extends ENTITE{
    private int pv;
    private SkinGorille skin;

    public Gorille(int x , int y, int pv){
        super(x,y);
        this.pv = pv;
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
}
