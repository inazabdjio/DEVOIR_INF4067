package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_2;

public class DList {
    private Object o;

    public DList(Object o) {
        this.o = o;
    }


    public void insertHead(Object o) {
        System.out.println("Inserer en tete: " + o);

    }

    public void insertTail(Object o) {
        System.out.println("Inserer en queue: " + o);

    }

    public Object removeHead() {
        System.out.println("Supprimer en tete: " + o);
        return o;
    }

    public Object removeTail() {
        System.out.println("supprimer en queue: " + o);
        return o;
    }

    public Object getHead () {
        System.out.println("Recuperer en tete: " + o);
        return o;
    }

    public Object getTail () {
        System.out.println("Recuperer en queue: " + o);
        return o;
    }

}
