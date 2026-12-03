package PATRON_DE_STRUCTURATION.PATRON_ADAPTER.EXERCICE_3;

public class AdaptRectangle implements ICarre{
    private Rectangle r;
    private float cote;

    public AdaptRectangle(float cote){
        this.cote = cote;
        this.r = new Rectangle();
    }

    @Override 
    public float perimetre() {
        r.setLong(cote);
        r.setLarg(cote);
        return r.perimetre();
    }

    @Override
    public float aire() {
        r.setLong(cote);
        r.setLarg(cote);
        return r.aire();
    }
}