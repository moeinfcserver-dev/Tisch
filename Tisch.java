public class Tisch
{
    private String material;
    private int hoehe;
    private boolean ausziehbar;
    
    
    

    public Tisch(String material,int hoehe, boolean ausziehbar)
    {
        setMaterial(material);
        setHoehe(hoehe);
        setAusziehbar(ausziehbar);
        
    }
    
    public Tisch(int hoehe, boolean ausziehbar)
    {
        setMaterial("UNKN");
        setHoehe(hoehe);
        setAusziehbar(ausziehbar);
        
    }
    public Tisch( boolean ausziehbar)
    {
        setMaterial("UNKN");
        setHoehe(0);
        setAusziehbar(ausziehbar);
        
    }
    public Tisch()
    {
        setMaterial("UNKN");
        setHoehe(0);
        setAusziehbar(false);
        
    }

    public void setMaterial(String material)
    {
        this.material = material;
    }
    public void setHoehe(int hoehe)
    {
        if ((hoehe >=20) && (hoehe <=150))
        {
        this.hoehe = hoehe;
    }
    else
    {
        System.out.println("Fehler: ungueltiger Hoehe!");
        this.hoehe =20;
    }
}

    public void setAusziehbar(boolean ausziehbar)
    {
        this.ausziehbar = ausziehbar;
    }

    public String getMaterial()
    {
        return material;
    }
    public int getHoehe()
    {
        return hoehe;
    }
    public boolean getAusziehbar()
    {
        return ausziehbar;
    }
    
    public void printTisch()
{
    if (ausziehbar == true)
    {
        System.out.println("Tisch: " + material + " - " + hoehe + " cm - ausziehbar");
    }
    else
    {
        System.out.println("Tisch: " + material + " - " + hoehe + " cm - nicht ausziehbar");
    }
}

}