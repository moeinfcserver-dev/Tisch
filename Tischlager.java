public class Tischlager
{
    private String name;
    private Tisch tisch0;
    private Tisch tisch1;
    private Tisch tisch2;

    public Tischlager()
    {
        this("SuperTischlager");
    }

    public Tischlager(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void hinzufugen(Tisch neu)
    {
        if (tisch0 == null)
        {
            tisch0 = neu;
        }
        else if (tisch1 == null)
        {
            tisch1 = neu;
        }
        else if (tisch2 == null)
        {
            tisch2 = neu;
        }
        else
        {
            System.out.println("Fehler: Das Tischlager ist voll!");
        }
    }

    public void printTischlager()
    {
        System.out.println(name);
        if (tisch0 != null) tisch0.printTisch();
        if (tisch1 != null) tisch1.printTisch();
        if (tisch2 != null) tisch2.printTisch();
    }

    public int anzTisch()
    {
        int anzahl = 0;
        if (tisch0 != null) anzahl++;
        if (tisch1 != null) anzahl++;
        if (tisch2 != null) anzahl++;
        return anzahl;
    }

    public int anzAusziehbar()
    {
        int anzahl = 0;
        if (tisch0 != null && tisch0.getAusziehbar()) anzahl++;
        if (tisch1 != null && tisch1.getAusziehbar()) anzahl++;
        if (tisch2 != null && tisch2.getAusziehbar()) anzahl++;
        return anzahl;
    }

    public int minHoehe()
    {
        int minimum = 999999;
        if (tisch0 != null && tisch0.getHoehe() < minimum) minimum = tisch0.getHoehe();
        if (tisch1 != null && tisch1.getHoehe() < minimum) minimum = tisch1.getHoehe();
        if (tisch2 != null && tisch2.getHoehe() < minimum) minimum = tisch2.getHoehe();
        return minimum;
    }

    public int maxHoehe()
    {
        int maximum = -9999;
        if (tisch0 != null && tisch0.getHoehe() > maximum) maximum = tisch0.getHoehe();
        if (tisch1 != null && tisch1.getHoehe() > maximum) maximum = tisch1.getHoehe();
        if (tisch2 != null && tisch2.getHoehe() > maximum) maximum = tisch2.getHoehe();
        return maximum;
    }

    public int maxHoeheOhneAusziehbar()
    {
        int maximum = -9999;
        if (tisch0 != null && !tisch0.getAusziehbar() && tisch0.getHoehe() > maximum)
            maximum = tisch0.getHoehe();
        if (tisch1 != null && !tisch1.getAusziehbar() && tisch1.getHoehe() > maximum)
            maximum = tisch1.getHoehe();
        if (tisch2 != null && !tisch2.getAusziehbar() && tisch2.getHoehe() > maximum)
            maximum = tisch2.getHoehe();
        return maximum;
    }
}
