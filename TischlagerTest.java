import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TischlagerTest
{
    @Test
    public void konstruktorenUndName()
    {
        assertEquals("SuperTischlager", new Tischlager().getName());
        Tischlager lager = new Tischlager("Lager A");
        assertEquals("Lager A", lager.getName());
        lager.setName("Lager B");
        assertEquals("Lager B", lager.getName());
    }

    @Test
    public void anzahlUndVollesLager()
    {
        Tischlager lager = new Tischlager();
        assertEquals(0, lager.anzTisch());
        lager.hinzufugen(new Tisch("Holz", 40, false));
        assertEquals(1, lager.anzTisch());
        lager.hinzufugen(new Tisch("Metall", 70, true));
        assertEquals(2, lager.anzTisch());
        lager.hinzufugen(new Tisch("Glas", 100, false));
        assertEquals(3, lager.anzTisch());
        lager.hinzufugen(new Tisch("Kunststoff", 150, true));
        assertEquals(3, lager.anzTisch());
        assertEquals(40, lager.minHoehe());
        assertEquals(100, lager.maxHoehe());
        assertEquals(1, lager.anzAusziehbar());
    }

    @Test
    public void ausziehbareTischeVonNullBisDrei()
    {
        Tischlager lager = new Tischlager();
        assertEquals(0, lager.anzAusziehbar());
        lager.hinzufugen(new Tisch("Holz", 20, true));
        assertEquals(1, lager.anzAusziehbar());
        lager.hinzufugen(new Tisch("Metall", 75, true));
        assertEquals(2, lager.anzAusziehbar());
        lager.hinzufugen(new Tisch("Glas", 150, true));
        assertEquals(3, lager.anzAusziehbar());
    }

    @Test
    public void keineAusziehbarenTische()
    {
        Tischlager lager = new Tischlager();
        lager.hinzufugen(new Tisch("Holz", 20, false));
        assertEquals(0, lager.anzAusziehbar());
        lager.hinzufugen(new Tisch("Metall", 75, false));
        assertEquals(0, lager.anzAusziehbar());
        lager.hinzufugen(new Tisch("Glas", 150, false));
        assertEquals(0, lager.anzAusziehbar());
    }

    @Test
    public void extremwerteImLeerenLager()
    {
        Tischlager lager = new Tischlager();
        assertEquals(999999, lager.minHoehe());
        assertEquals(-9999, lager.maxHoehe());
        assertEquals(-9999, lager.maxHoeheOhneAusziehbar());
    }

    @Test
    public void minimumAmErstenPlatz()
    {
        assertEquals(20, lagerMitHoehen(20, 75, 150).minHoehe());
    }

    @Test
    public void minimumAmZweitenPlatz()
    {
        assertEquals(20, lagerMitHoehen(75, 20, 150).minHoehe());
    }

    @Test
    public void minimumAmDrittenPlatz()
    {
        assertEquals(20, lagerMitHoehen(75, 150, 20).minHoehe());
    }

    @Test
    public void maximumAmErstenPlatz()
    {
        assertEquals(150, lagerMitHoehen(150, 75, 20).maxHoehe());
    }

    @Test
    public void maximumAmZweitenPlatz()
    {
        assertEquals(150, lagerMitHoehen(75, 150, 20).maxHoehe());
    }

    @Test
    public void maximumAmDrittenPlatz()
    {
        assertEquals(150, lagerMitHoehen(20, 75, 150).maxHoehe());
    }

    @Test
    public void maximumOhneAusziehbarBeiNurAusziehbaren()
    {
        Tischlager lager = new Tischlager();
        lager.hinzufugen(new Tisch("Holz", 20, true));
        lager.hinzufugen(new Tisch("Metall", 75, true));
        lager.hinzufugen(new Tisch("Glas", 150, true));
        assertEquals(-9999, lager.maxHoeheOhneAusziehbar());
    }

    @Test
    public void maximumOhneAusziehbarBeiGemischterBelegung()
    {
        Tischlager lager = new Tischlager();
        lager.hinzufugen(new Tisch("Holz", 60, false));
        lager.hinzufugen(new Tisch("Metall", 150, true));
        lager.hinzufugen(new Tisch("Glas", 100, false));
        assertEquals(150, lager.maxHoehe());
        assertEquals(100, lager.maxHoeheOhneAusziehbar());
    }

    private Tischlager lagerMitHoehen(int erste, int zweite, int dritte)
    {
        Tischlager lager = new Tischlager();
        lager.hinzufugen(new Tisch("Holz", erste, false));
        lager.hinzufugen(new Tisch("Metall", zweite, true));
        lager.hinzufugen(new Tisch("Glas", dritte, false));
        return lager;
    }
}
