package org.example.projet_ihm.MODEL;

public abstract class ENTITE {
    protected int x;
    protected int y;
    protected boolean mort;

    public ENTITE(int x, int y){
        this.x = x;
        this.y = y;
        mort=false;
    }

    public int getPosx() {
        return x;
    }

    public int getPosy() {
        return y;
    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    public boolean getMort(){
        return mort;
    }
}
