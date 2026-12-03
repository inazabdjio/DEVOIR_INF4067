package PATRON_DE_STRUCTURATION.PATRON_COMPOSITE.EXERCICE;

public class FichierPdf extends ElementSystemeFichier{

    public FichierPdf(String nom) {
        super(nom, "pdf");
    }

    @Override
    public void decrire() {
        System.out.println("Fichier -> nom : " + getNom() + " | type : " + getType());
    }
    
}
