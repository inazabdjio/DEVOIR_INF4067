package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_3;

public class Main {
    public static void main(String[] args) {
        ICarre carre = new AdaptRectangle(5.0f);
        System.out.println("Périmètre du carré : " + carre.perimetre());
        System.out.println("Aire du carré : " + carre.aire());
    }
}