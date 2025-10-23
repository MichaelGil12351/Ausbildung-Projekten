package Maumau;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Player
{

	Scanner sc = new Scanner(System.in);
	private String m_name;
	private final ArrayList<CardMaumau> m_handCards = new ArrayList<>();

	public Player(String p_name)
	{
		m_name = p_name;
	}

	public void setName(String p_name)
	{
		m_name = p_name;
	}

	public String getName()
	{
		return m_name;
	}

	public ArrayList getCard(int numOfCards, ArrayList<CardMaumau> p_cardsDeck)
	{

		for (int i = 0; i < numOfCards; i++)
		{
			m_handCards.add(p_cardsDeck.get(0));
			p_cardsDeck.remove(0);
		}
		return m_handCards;
	}

	public ArrayList<CardMaumau> getHandCards()
	{
		return m_handCards;
	}
	public int getValueofCards() {
		int totalPoints = 0;
		for (int i = 0; i < m_handCards.size(); i++)
		{
			totalPoints+=m_handCards.get(i).getValue();

		}
		return totalPoints;
	}
	public void pullFirstCard(ArrayList<CardMaumau> p_card)
	{
		System.out.println("The top card is: " + p_card.get(0).getValue() + " " + p_card.get(0).getColor());
		m_handCards.add(p_card.get(0));
	}

	public ArrayList<CardMaumau> removeCard(CardMaumau p_cardToRemove)
	{
		m_handCards.remove(p_cardToRemove);
		return m_handCards;
	}

	@Override
	public String toString()
	{

		return "Name: " + this.m_name
				+ "Card" + m_handCards;

	}

	public String chooseColor(CardMaumau p_card, String p_Color)
	{
		String newColor = "j";
		p_Color = p_card.getColor();
		return newColor;

	}

	public CardMaumau selectCard()
	{

		CardMaumau selectedCard = null;
		boolean ok = false;
		while (!ok)
		{

			try
			{
				System.out.print("Select a Card: ");
				selectedCard = m_handCards.get(sc.nextInt());
				ok = true;
			}
			catch (IndexOutOfBoundsException e)
			{
				System.out.println("range out, please another card ");

			}
			catch (InputMismatchException x)
			{
				System.out.println("only numbers please ");
				sc.next();

			}

		}
		return selectedCard;
	}

}
