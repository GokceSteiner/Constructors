public class Computer
{
    private String hersteller;
    private int preis;
    private boolean laptop;
    
    public Computer (String neuHersteller,int neuPreis,boolean neuLaptop)
    {
        setHersteller(neuHersteller);
        setPreis(neuPreis);
        setLaptop(neuLaptop);
        
    }
    
    public Computer(int neuPreis)
    {
        setHersteller("Lenovo");
        setPreis(neuPreis);
        setLaptop(false);        
        
    }
    
    public Computer()
    {
        setHersteller("Acer");
        setPreis(1500);
        setLaptop(false);
    }
    
    
    public String getHersteller()
    {
        return hersteller;
    }
    
    public int getPreis()
    {
        return preis;
    }
    
    public boolean getLaptop()
    {
        return laptop;
    }
    
    public void setHersteller(String neuHersteller)
    {
        hersteller = neuHersteller;
    }
    
    public void setPreis(int neuPreis)
    {
        preis = neuPreis;
    }
    
    public void setLaptop(boolean neuLaptop)
    {
        laptop = neuLaptop;
    }

}
