package org.example.projet_ihm.MODEL;

public abstract class ENTITE {
    private int x;
    private int y;

    public ENTITE(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }
}
