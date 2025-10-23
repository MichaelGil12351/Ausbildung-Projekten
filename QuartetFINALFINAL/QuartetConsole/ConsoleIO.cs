using System;
using System.Collections.Generic;
using QuartetBackend;


namespace QuartetConsole
{
	public class ConsoleIO : IIOProvider
	{
		public IQuartetInfo QuartetInfo { get; set; }
		public void ShowHandPlayer(Player p_player)
		{
			Console.ForegroundColor = ConsoleColor.Yellow;
			WriteOnScreen("Turn of " + p_player.Name);
			Console.ResetColor();
			foreach (Card cards in p_player.HandCards)
			{
				WriteOnScreen(cards.ToString());
			}
		}
		public void IsQuarttet()
		{
			WriteOnScreen("Quarttet!");
		}
		public int InputPlayerCount()
		{
			int playerCount;
			bool validInput;
			do
			{
				WriteOnScreen("Enter the number of Player (Enter: " + 1 + "-" + 4 + ")");
				string input = ReadUserInput();
				validInput = int.TryParse(input, out playerCount);
			}
			while (!validInput || playerCount < 1 || playerCount > 4);

			return playerCount;

		}
		public string InputPlayerName(int playerIdx)
		{
			String playerName;
			do
			{
				WriteOnScreen("Enter the name of Player: ");
				playerName = ReadUserInput();
			}
			while (playerName == "");

			return playerName;
		}

		public int InputWhichPlayerToAsk()
		{
			Console.ForegroundColor = ConsoleColor.Red;
			WriteOnScreen("Which Player do you want to ask");
			Console.ResetColor();
			string playerToAsk = ReadUserInput();
			int indexOfPlayerToAsk = int.Parse(playerToAsk);
			return indexOfPlayerToAsk;
		}
		public void WinTheRound()
		{
			Console.ForegroundColor = ConsoleColor.Blue;
			WriteOnScreen("Yes I have, take it");
			Console.ResetColor();
		}
		public void LoseTheRound()
		{
			Console.ForegroundColor = ConsoleColor.Blue;
			WriteOnScreen("Ne, I dont have this card");
			Console.ResetColor();
		}
		public void ErrorCurrentPlayerAsking()
		{
			WriteOnScreen("You cant ask yourself bro, do again");
		}
		public void WriteOnScreen(string p_output)
		{
			Console.WriteLine(p_output);
		}
		public string ReadUserInput()
		{
			string output = Console.ReadLine();
			if (output.ToUpper().Equals("EXIT"))
				ExitApp();
			return output;
		}
		public void ExitApp()
		{
			Environment.Exit(0);
		}

		public string InputIdentifierChoice()
		{
			string identifierChoice;

			bool validInput = true;
			do
			{
				WriteOnScreen("Do you have this card? " + "askedPlayer" + "(Input: A1,.., H4)");
				identifierChoice = ReadUserInput().ToUpper();

			}
			while (!validInput);
			return identifierChoice;
		}
		public string InputValueOfCard()
		{
			string valueOfCard;
			Console.ForegroundColor = ConsoleColor.Red;
			WriteOnScreen("Which Value do you want to compare?: ");
			Console.ResetColor();
			valueOfCard = ReadUserInput().ToUpper();
			return valueOfCard;
		}
		public void ShowPlayerList(List<Player> p_playerList)
		{
			Console.WriteLine("The Players are: ");

			foreach (Player player in p_playerList)
			{
				Console.WriteLine("-" + player.Name);
			}
		}

		public string SelectedSelectedIdentifier(Player p_player)
		{
			string identifierChoice;
			bool validInput = true;
			do
			{
				WriteOnScreen("Do you have this card? " + p_player.Name + "(Input: A1,.., H4)");
				identifierChoice = ReadUserInput().ToUpper();
			}
			while (!validInput);
			return identifierChoice;
		}
		public void ErrorLetterWhenNumber()
		{
			WriteOnScreen("Put the number of the player not the name pls");
		}
		public void SetGameState(GameCases p_state)
		{
			throw new NotSupportedException();
		}
		public void InputHandCardsPlayerCount(List<Player> playerList)
		{
			foreach (Player player in playerList)
			{
				WriteOnScreen($"Numbers of cards from "+ player.Name +"= " + player.HandCards.Count);
			}
		}
	}
}
