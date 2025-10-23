package aufgabe3;

public class pizzaMargherita implements pizzaStore {

    private final String m_size;
    private double m_price;
    private final String[] zutaten = {"Tomaten", "Kaese", "Teig"};

    public pizzaMargherita(String p_size)
    {
        m_size = p_size;
        if(p_size.equalsIgnoreCase("small"))
            m_price = 0.75*preis;
        else if(p_size.equalsIgnoreCase("big"))
            m_price = 1.25*preis;
        else
            m_price = preis;
    }

    public String getSize()
    {
        return m_size;
    }

    @Override
    public double getPreis() {
        return preis;
    }

    @Override
    public String []getZutaten() {
        return zutaten;
    }

}
