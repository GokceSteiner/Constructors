public class Labor
{
    private String gebaude;
    private int stock;
    private boolean beamer;
    
    public Labor (String neuGebaude, int neuStock, boolean neuBeamer)
    {
        setGebaude(neuGebaude);
        setStock(neuStock);
        setBeamer(neuBeamer);
    }
    
    public Labor(String neuGebaude)
    {
        setGebaude(neuGebaude);
        setStock(2);
        setBeamer(true);
    }
    
    public Labor()
    {
        setGebaude("A");
        setStock(2);
        setBeamer(false);
    }
    
    public String getGebaude()
    {
        return gebaude;
    }
    
    public int getStock()
    {
        return stock;
    }
    
    public boolean getBeamer()
    {
        return beamer;
    }
    
    public void setGebaude(String neuGebaude)
    {
        gebaude = neuGebaude;
    }
    
    public void setStock(int neuStock)
    {
        stock = neuStock;
    }
    
    public void setBeamer(boolean neuBeamer)
    {
        beamer = neuBeamer;
    }
}