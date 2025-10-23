package Maumau;

import java.util.ArrayList;
import java.util.InputMismatchException;

import java.util.Scanner;

public class Table
{

	Scanner sc = new Scanner(System.in);

	int m_playerAmount = 0;
	boolean m_playable;
	ArrayList<Player> m_playerList = new ArrayList<>();
	Deck m_tableDeck = new Deck();
	ArrayList<CardMaumau> m_discardPile = new ArrayList<>();
	boolean availableCard = false;
	boolean m_winner = false;
	CardMaumau topCard;
	CardMaumau m_topCard;
	Player player;
	boolean m_isSevenActive = false;
	boolean m_skipTurn = false;
	boolean m_changeColor = false;
	boolean m_isEightActive = false;

	public void createPlayerList()
	{
		boolean isValid = false;
		do
		{System.out.println("Welcome to Maumau");
			//Create players

			try
			{
				System.out.println("Enter the number of player (2-4)");

				m_playerAmount = sc.nextInt();
				isValid = true;
			}
			catch (InputMismatchException e)
			{
				System.out.println("please only numbers ");
				sc.next();
			}

			if (m_playerAmount >= 2 & m_playerAmount <= 4)
			{
				m_playable = true;
			}
			else
			{
				System.out.println("only from 2 to 4 players can enter");
			}
		}
		while (!m_playable || !isValid);
		//Deck erstellen
		m_tableDeck.createDeck();
		for (int i = 0; i < m_playerAmount; i++)
		{
			System.out.println("Enter the name of player " + (i + 1));

			player = new Player(sc.next());
			//Karte austeilen
			player.getCard(5, m_tableDeck.getCards());
			m_playerList.add(player);

		}
		m_discardPile.add(m_tableDeck.drawCard());

		m_topCard = m_discardPile.get(0);
		System.out.println("The top card is: " + m_topCard);
	}

	public void round()
	{

		topCard = m_topCard;

		do
		{

			for (int i = 0; i < m_playerList.size(); i++)
			{
				m_skipTurn = false;
				//7 prüfung
				if (m_isSevenActive)
				{
					m_isSevenActive = false;
					player = m_playerList.get(i);
					player.getCard(2, m_tableDeck.getCards());
				}

				else if (m_isEightActive)
				{
					m_skipTurn = true;
					m_isEightActive = false;
				}
				while (!m_skipTurn)
				{
					player = m_playerList.get(i);
					System.out.println("Turn of player " + player.getName());
					//Zeig die Karten von der Spieler
					showHand(player);
					do
					{

						//Check ob irgendwelche Card from m_handcards mit der TopCard passt
						if (checkHand(player))
						{ //Auswahl einer Karte
							try
							{
								CardMaumau selectedCard = player.selectCard();

								if (checkCard(selectedCard, topCard))
								{	//Check ob eine Besondere Karte gibt und wenn ja, remove diese karte von handCards
									checkSpecialCards(player, selectedCard);
									player.getHandCards().remove(selectedCard);
									topCard = selectedCard;
									if (m_changeColor)
									{
										m_changeColor = false;
										topCard.setM_color(sc.next());

									}
									System.out.println("The top card is: " + topCard);
									availableCard = true;
								}
								else
								{
									System.out.println("please select another card");
									availableCard = false;
								}
							}
							catch (Exception e)
							{
							}
						}
						else
						{
							System.out.println("+1 Card!");
							System.out.println("------------------------------------------------------------------------");
							player.getCard(1, m_tableDeck.getCards());
							System.out.println("The top card is: " + topCard);
						}
						m_skipTurn = true;

						//Überpruft ob der Spieler keine karte mehr hat
						if (player.getHandCards().isEmpty())
						{

							System.out.println(player.getName() + " Win the game!");
							m_winner = true;
							break;
						}

						else
						{
							m_winner = false;
						}

					}
					while (!availableCard);
				}
			}

		}
		while (!m_winner);

	}

	public void showHand(Player p_player)
	{
		System.out.println("Your cards are now: ");
		for (int j = 0; j < p_player.getHandCards().size(); j++)
		{

			CardMaumau card = p_player.getHandCards().get(j);
			System.out.println(j + " " + card.toStringMaumau());
		}

	}

	public void checkSpecialCards(Player p_Player, CardMaumau p_selectedCard)
	{

		if (p_selectedCard.getValue() == 7)
		{
			System.out.println("nächste spieler musst 2 karte ziehen ");
			m_isSevenActive = true;
		}
		if (p_selectedCard.getValue() == 8)
		{
			System.out.println("nächste spieler kann nicht spielen ");
			m_isEightActive = true;

		}
//		else if (p_selectedCard.getValue().toLowerCase().equals("bube"))
//		{
//			System.out.println("Enter the new Color (Pik, Kreuz, Dame, Herz): ");
//
//			m_changeColor = true;

//		}

	}

	public boolean checkHand(Player p_player)
	{
		boolean availiable = false;
		for (int i = 0; i < p_player.getHandCards().size(); i++)
		{
			if (checkCard( p_player.getHandCards().get(i), topCard))
			{
				availiable = true;
				break;
			}
			else
			{

				availiable = false;
			}
		}

		return availiable;
	}

	private boolean checkCard( CardMaumau p_selectedCard, CardMaumau p_topCard)
	{
		if (p_selectedCard.getColor().equals(p_topCard.getColor()))
		{

			return true;

		}
//		else if (p_selectedCard.getValue().equals(p_topCard.getValue()))
//		{
//
//			return true;
//		}
//		else if (p_selectedCard.getValue() == "Bube")
//		{
//
//			return true;
//		}
//		else
//		{
//			return false;
//
//		}
return false;
	}

}
