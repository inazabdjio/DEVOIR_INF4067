package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_2;

public class Main {
    
    public static void main (String args[]) {

        DList dl = new DList("Element 1");
        Stack stack = new DListImpStack(dl);

        stack.push("Element 2");
        stack.push("Element 3");

        stack.pop();
        
    }
}
