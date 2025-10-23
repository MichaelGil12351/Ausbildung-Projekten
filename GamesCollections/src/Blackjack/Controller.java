package Blackjack;

import Maumau.CardMaumau;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import Maumau.Deck;

//Enums für die Verhaltens meines Spilers
enum ActionEnum
{
	HIT("hit"),
	DOUBLE("double"),
	STAND("stand"),
	SPLIT("split"),;

	private String m_value;

	ActionEnum(String p_value)
	{
		m_value = p_value;
	}

	@Override
	public String toString()
	{
		return m_value;
	}
}

public class Controller

{

	Scanner m_sc = new Scanner(System.in);

	Deck m_tableDeck = new Deck();
	ArrayList<BlackJackPlayer> m_playerList = new ArrayList<>();
	BlackJackPlayer m_dealer = new BlackJackPlayer("dealer");
	ArrayList<BlackJackPlayer> m_playerDealerList = new ArrayList<>();
	final float totalMoney = 500;
	int m_playerAmount;
	boolean isfirstRound = true;
	BlackJackPlayer m_player = null;

	void preparationOfGame()
	{
		boolean isValid = false;
		boolean playable = false;

		BlackJackPlayer player;
		do
		{
			System.out.println("Welcome to Blackjack!");
			//Nummer vom Spilers
			try
			{

				System.out.println("Enter the number of player (2-6)");

				m_playerAmount = m_sc.nextInt();
				isValid = true;
			}
			catch (InputMismatchException e)
			{
				System.out.println("please only numbers ");
				m_sc.next();
			}

			if (m_playerAmount >= 2 & m_playerAmount <= 6)
			{
				playable = true;
			}
			else
			{
				System.out.println("only from 2 to 6 players can enter");
			}
		}
		while (!playable || !isValid);

		//Name und Wette vom Spielers
	}

	public void newRound()
	{

		m_tableDeck.createDeckBJ();

		for (int i = 0; i < m_playerAmount; i++)
		{
			if (isfirstRound)
			{
				System.out.print("enter name: ");
				String name = m_sc.next();
				
				m_player = new BlackJackPlayer(totalMoney, name );
				m_player.getCard(2, m_tableDeck.getCards());

				m_playerList.add(m_player);  //clear para la nueva ronda
				m_playerDealerList.add(m_player);
			}
			else
			{

				m_playerList.get(i).getHandCards().clear();
				m_playerList.get(i).getCard(2, m_tableDeck.getCards());

			}
			if (!isfirstRound)
			{
				m_dealer.getHandCards().clear();

			}

		}

		//Karte zur Dealer und Implementation vom Spielers in die Liste
		m_dealer.getCard(2, m_tableDeck.getCards());
		m_playerDealerList.add(m_dealer);
		isfirstRound = false;
	}

	 public void round()
	{
		boolean isAssOn = false;
		boolean endGame = false;

		ArrayList<BlackJackPlayer> winner = new ArrayList<>();
		boolean isOver;
		// Spielers ohne den Dealer, Karten Zeigen.
		for (BlackJackPlayer currentPlayer : m_playerList)
		{

			System.out.println("Player " + currentPlayer.getName());
			System.out.println("There are your cards");
			System.out.println(currentPlayer.getHandCards().toString());
			System.out.println("\n");

		}

		System.out.println("Dealer \n[" + m_dealer.getHandCards().get(0) + ", ??]");
		System.out.println("\n");
		//Spilers mit dem Dealer
		for (BlackJackPlayer playerRound : m_playerDealerList)
		{

			do
			{
				int totalPoints;
				if (!playerRound.getName().equals("dealer")) // Am bestens verwendest du booleans statt Strings
				{
					totalPoints = playerRound.getValueofCards();
					System.out.println(playerRound.getName() + " is your turn");
					System.out.println(playerRound.getHandCards().toString());

					if (playerRound.getHandCards().get(0).getValue() == 1)
					{
						isAssOn(playerRound, playerRound.getHandCards().get(0));

					}
					else if (playerRound.getHandCards().get(1).getValue() == 1)
					{
						isAssOn(playerRound, playerRound.getHandCards().get(1));
						isAssOn = true;

					}
					else
					{
						isAssOn = false;
					}

					if (totalPoints < 21)
					{

						selectionOfAction(playerRound);
						System.out.println("points: " + playerRound.getValueofCards());
					}
					else
					{
						System.out.println("You lose ");
					}

				}
				else
				{
					totalPoints = m_dealer.getValueofCards();
					if (totalPoints < 17)
					{
						do
						//Play dealer
						{
							System.out.println("Dealer cards are: " + m_dealer.getHandCards());
							System.out.println("The turn of the dealer ");
							m_dealer.getCard(1, m_tableDeck.getCards());
							System.out.println("Dealer cards are now: " + m_dealer.getHandCards());
							if (totalPoints < 21)
								totalPoints = m_dealer.getValueofCards();
							else
							{
								break;
							}

						}
						while (totalPoints < 17 && m_dealer.getValueofCards() < 21);

					}
					else
					{
						break;

					}
					System.out.println("the points are " + totalPoints);
					System.out.println("turn of the dealer is over");

				}

				isOver = false;

			}
			while (isOver);

		}
		//Überprufen von Gewinner
		for (BlackJackPlayer player : m_playerList)
		{
			if (checkWinner(player) == true)
			{
				winner.add(player);

			}
		}

		if (winner.isEmpty())
			winner.add(m_dealer);

		//Get Name von Gewinner in der Liste
		for (int i = 0; i < winner.size(); i++)
		{
			if (!winner.contains(m_dealer))
				System.out.println("Winner " + winner.get(i).getName());
			else
			{
				System.out.println("The dealer won");
				break;
			}
		}

	}

	// Spielerverhalten
	public void SelectionAction(BlackJackPlayer p_player, ActionEnum p_selectedMoveString)
	{

		if (p_selectedMoveString == ActionEnum.HIT)
		{
			boolean valid = false;
			String answer;
			do
			{
				if (p_player.getValueofCards() < 21)
				{
					p_player.getCard(1, m_tableDeck.getCards());

					System.out.println("your cards are " + p_player.getHandCards());
					if (p_player.getValueofCards() > 21)
					{
						break;
					}
					else
					{
						System.out.println("one card more? Y or N");
						answer = m_sc.next();
					}
				}
				else
				{
					System.out.println("you have more as 21 points");
					break;
				}

				if (answer.equalsIgnoreCase("y"))
				{
					valid = false;
				}
				else
				{
					valid = true;
				}

			}

			while (!valid);

		}
		else if (p_selectedMoveString == ActionEnum.DOUBLE)
		{
			System.out.println("Double down");
			System.out.println("new bet?: ");
			p_player.setBetMoney(m_sc.nextFloat());
			p_player.getCard(1, m_tableDeck.getCards());
			System.out.println("your cards are now: " + p_player.getHandCards());

		}
		else if (p_selectedMoveString == ActionEnum.STAND)
		{
			System.out.println("Stand");
		}
		else if (p_selectedMoveString == ActionEnum.SPLIT)
		{
			if (p_player.getHandCards().get(0).getValue() == p_player.getHandCards().get(1).getValue())
			{
				System.out.println("mazo 1");
				System.out.println(p_player.getHandCards().get(0).toString());
				System.out.println("mazo 2");
				System.out.println(p_player.getHandCards().get(1).toString());
			}
			else
			{
				System.out.println("you dont have the same card");
				selectionOfAction(p_player);
			}

		}

	}

	public void selectionOfAction(BlackJackPlayer p_player)
	{
		boolean valid;
		ActionEnum selectedAction = null;
		System.out.println(ActionEnum.HIT + "," +ActionEnum.DOUBLE + ", stand, split? ");
		String selectedActionString = m_sc.next();
		do
		{
			try
			{
				selectedAction = ActionEnum.valueOf(selectedActionString.toUpperCase());
			}
			catch (Exception e)
			{
				//NOP
			}
			if(selectedAction != null)
				valid= true;
			else
			{
				System.out.println("incorrect, please try again ");
				selectedActionString = m_sc.next();
				valid = false;
			}

			if (ActionEnum.HIT.toString().equals(selectedActionString))
			{
				selectedAction = ActionEnum.HIT;
				valid = true;
			}
			else if (selectedActionString.equals("double"))
			{
				selectedAction = ActionEnum.DOUBLE;
				valid = true;
			}
			else if (selectedActionString.equals("stand"))
			{
				selectedAction = ActionEnum.STAND;
				valid = true;
			}
			else if (selectedActionString.equals("split"))
			{
				selectedAction = ActionEnum.SPLIT;
				valid = true;
			}
			else
			{
				System.out.println("incorrect, please try again ");
				selectedActionString = m_sc.next();
				valid = false;
			}
		}
		while (!valid);
		SelectionAction(p_player, selectedAction);

	}
	// Überpruft der Gewinner

	public boolean checkWinner(BlackJackPlayer p_player)
	{
		boolean isWinner = false;

//
		if (m_dealer.getValueofCards() > 21)
		{
			isWinner = true;
		}
		else
		{
			if (p_player.getValueofCards() > m_dealer.getValueofCards() && p_player.getValueofCards() <= 21)
			{

				isWinner = true;
			}
			else
			{
				isWinner = false;
			}
		}
		return isWinner;
	}

	public void isAssOn(BlackJackPlayer p_player, CardMaumau p_card)  //automatico 1 si el hand<21
	{

		if (p_card.getValue() == 1)
		{

			if (p_player.getValueofCards() < 21)
			{
				p_card.setM_value(1);
			}
			else
			{
				p_card.setM_value(11);
			}
		}
	}

}
