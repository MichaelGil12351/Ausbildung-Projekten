package Maumau;

import java.util.ArrayList;

import java.util.Collections;

public class Deck
{

	private final String[] m_color =
	{
		"Kreuz", "Karo", "Herz", "Pik"
	};

	private final int[] m_value =
	{
		1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10,10
	};
	private final String[] m_valueMaumau =
	{
		"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"
	};
	private final String[] m_name =
	{
		"Ass", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Bube", "Dame", "Koenig",
	};

	private ArrayList<CardMaumau> m_cardsDeck;

	public ArrayList<CardMaumau> getCards()
	{
		return m_cardsDeck;

	}

	public void setM_cardsDeck(ArrayList<CardMaumau> m_cardsDeck)
	{
		this.m_cardsDeck = m_cardsDeck;
	}

	public Deck()
	{

	}

	public void createDeck()
	{
		m_cardsDeck = new ArrayList<>();

		for (int i = 0; i < m_color.length; i++)
		{
			for (int j = 0; j < m_valueMaumau.length; j++)
			{
				m_cardsDeck.add(new CardMaumau(m_color[i], m_valueMaumau[j]));
			}
		}
		Collections.shuffle(m_cardsDeck);
	}

	public void createDeckBJ()
	{
		m_cardsDeck = new ArrayList<>();

		for (String m_color1 : m_color)
		{
			for (int k = 0; k < m_value.length; k++)
			{
m_cardsDeck.add(new CardMaumau(m_color1, m_value[k], m_name[k]));
			}
		}
		Collections.shuffle(m_cardsDeck);
	}

	public int getSize()
	{
		return m_cardsDeck.size();
	}

	public CardMaumau drawCard()
	{
		CardMaumau card = m_cardsDeck.get(m_cardsDeck.size() - 1);
		m_cardsDeck.remove(card);
		return card;
	}
}
