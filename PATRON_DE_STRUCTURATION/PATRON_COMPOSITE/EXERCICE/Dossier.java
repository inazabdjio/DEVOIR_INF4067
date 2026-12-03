package PATRON_DE_STRUCTURATION.PATRON_COMPOSITE.EXERCICE;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends ElementSystemeFichier {
    private List<ElementSystemeFichier> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void decrire() {
        System.out.println("Dossier -> nom : " + getNom() + " | type : " + getType());
        for (ElementSystemeFichier e : elements) {
            e.decrire();
        }
    }

    @Override
    public void ajouter(ElementSystemeFichier e) {
        elements.add(e);
    }

    @Override
    public void supprimer(ElementSystemeFichier e) {
        elements.remove(e);
    }

    @Override
    public ElementSystemeFichier obtenir(int index) {
        return elements.get(index);
    }
}