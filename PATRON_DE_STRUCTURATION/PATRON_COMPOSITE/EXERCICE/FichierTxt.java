package PATRON_DE_STRUCTURATION.PATRON_COMPOSITE.EXERCICE;

public class FichierTxt extends ElementSystemeFichier {

    public FichierTxt(String nom) {
        super(nom, "txt");
    }

    @Override
    public void decrire() {
        System.out.println("Fichier -> nom : " + getNom() + " | type : " + getType());
    }
    
}
