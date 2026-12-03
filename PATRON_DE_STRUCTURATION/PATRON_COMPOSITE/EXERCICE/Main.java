package PATRON_DE_STRUCTURATION.PATRON_COMPOSITE.EXERCICE;

public class Main {
    public static void main(String[] args) {
        ElementSystemeFichier f1 = new FichierTxt("notes.txt");
        ElementSystemeFichier f2 = new FichierPdf("cours.pdf");
        ElementSystemeFichier f3 = new FichierTxt("todo.txt");

        ElementSystemeFichier sousDossier = new Dossier("TP");
        sousDossier.ajouter(f3);

        ElementSystemeFichier racine = new Dossier("INF4067");
        racine.ajouter(f1);
        racine.ajouter(f2);
        racine.ajouter(sousDossier);

        racine.decrire();
        System.out.println("Element a l'index 1 : " + racine.obtenir(1).getNom());
    }
}