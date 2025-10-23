package Maumau;

public class CardMaumau
{

	private String m_color;

	private int m_value;

	private String m_name;

	private String m_valueMaumau;

	public CardMaumau(String p_color, int p_value, String p_name)
	{
		this.m_color = p_color;
		this.m_value = p_value;
		this.m_name = p_name;
	}

	public String getColor()
	{
		return m_color;
	}

	public String getValueMaumau()
	{
		return m_valueMaumau;
	}

	public void setValueMaumau(String p_valueMaumau)
	{
		this.m_valueMaumau = p_valueMaumau;
	}

	public int getValue()
	{
		return m_value;
	}

	public void setM_value(int m_value)
	{
		this.m_value = m_value;
	}

	public void setM_color(String m_color)
	{
		this.m_color = m_color;
	}

	public CardMaumau(String m_color, String m_valueMaumau)
	{
		this.m_color = m_color;
		this.m_valueMaumau = m_valueMaumau;
	}

	@Override
	public String toString()
	{
		return m_color + " " + m_name;
	}
	public String toStringMaumau()
	{
		return m_color + " " + m_value;
	}
}
