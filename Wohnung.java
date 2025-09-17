public class Wohnung
{
    private String ort;
    private int preis;
    private int anzZimmer;
    private boolean balkon;
    
    public Wohnung(String neuOrt, int neuPreis, int neuAnzZimmer, boolean neuBalkon)
    {
        setOrt(neuOrt);
        setPreis(neuPreis);
        setAnzZimmer(neuAnzZimmer);
        setBalkon(neuBalkon);
    }
    
    public Wohnung(String neuOrt, boolean neuBalkon)
    {
        setOrt(neuOrt);
        setPreis(250000);
        setAnzZimmer(2);
        setBalkon(neuBalkon);
    }
    
    public Wohnung()
    {
        setOrt("Wien");
        setPreis(900200);
        setAnzZimmer(3);
        setBalkon(true);
    }
    
    public void setOrt(String neuOrt)
    {
        ort = neuOrt;
    }
    
    public void setPreis(int neuPreis)
    {
        preis = neuPreis;
    }
    
    public void setAnzZimmer(int neuAnzZimmer)
    {
        anzZimmer = neuAnzZimmer;
    }
    
    public void setBalkon(boolean neuBalkon)
    {
        balkon = neuBalkon;
    }


}
