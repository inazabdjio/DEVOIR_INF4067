package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_3;

public class Rectangle {
    private float longueur;
    private float largeur;

    public void setLong(float longueur) {
        this.longueur = longueur;
    }

    public void setLarg(float largeur) {
        this.largeur = largeur;
    }

    public float perimetre() {
        return 2 * (longueur + largeur);
    }

    public float aire() {
        return longueur * largeur;
    }
}