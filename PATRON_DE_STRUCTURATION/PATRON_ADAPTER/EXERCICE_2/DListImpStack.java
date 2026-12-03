package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_2;


public class DListImpStack implements Stack {
    private DList dl;

    public DListImpStack(DList dl) {
        this.dl = dl;
    }

    @Override
    public void push(Object o) {
        dl.insertHead(o);
}

    @Override
    public Object pop() {
        return dl.removeHead();
    }

    @Override
    public Object top() {
        return dl.getHead();
    }
}