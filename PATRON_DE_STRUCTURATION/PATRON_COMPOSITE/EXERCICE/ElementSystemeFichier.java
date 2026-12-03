package PATRON_DE_STRUCTURATION.PATRON_COMPOSITE.EXERCICE;

public abstract class ElementSystemeFichier {
    private String nom;
    private String type;

    public ElementSystemeFichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public abstract void decrire();

    public void ajouter(ElementSystemeFichier e) {
        throw new UnsupportedOperationException("Operation non supportee sur ce type d'element.");
    }

    public void supprimer(ElementSystemeFichier e) {
        throw new UnsupportedOperationException("Operation non supportee sur ce type d'element.");
    }

    public ElementSystemeFichier obtenir(int index) {
        throw new UnsupportedOperationException("Operation non supportee sur ce type d'element.");
    }
}