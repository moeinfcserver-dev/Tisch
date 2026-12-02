public class TestObjectReference
{
    public void testen()
    {
        Tisch a, b, c, d, e;

        b = new Tisch("Eiche", 74, true);
        a = new Tisch("Buche", 76, false);
        c = b;
        c.setHoehe(75);
        d = new Tisch("Glas", 70, false);
        e = a;

        b = d;
        b.setHoehe(72);
        a.setAusziehbar(false);
        e.setMaterial("Birke");

        d = c;
        d.setMaterial("Esche");
        d.setAusziehbar(false);
        c = new Tisch("Metall", 110, true);
        c.setHoehe(105);

        a = b;
        a.setMaterial("Nussbaum");
        e.setHoehe(68);
        b.setAusziehbar(true);

        d = e;
        d.setHoehe(71);
        e = new Tisch("Fichte", 80, false);
        e.setMaterial("Ahorn");

        System.out.println(a);
        a.printTisch();
        System.out.println(b);
        b.printTisch();
        System.out.println(c);
        c.printTisch();
        System.out.println(d);
        d.printTisch();
        System.out.println(e);
        e.printTisch();
    }
}