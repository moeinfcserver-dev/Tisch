import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class Tischtest
{
    @Test
    public void test_hoehe_zu_gering()
    {
        Tisch tisch;
        
        tisch = new Tisch ("Holz", 10, false);
        assertEquals(20, tisch.getHoehe());
        
    }
    
    @Test
public void test_hoehe_ok()
{
    Tisch tisch;

    tisch = new Tisch("Holz", 75, false);

    assertEquals(75, tisch.getHoehe());
}

@Test
public void test_hoehe_zuhoch()
{
    Tisch tisch;

    tisch = new Tisch("Holz", 180, false);

    assertEquals(20, tisch.getHoehe());
}
}