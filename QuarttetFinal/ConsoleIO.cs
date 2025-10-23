using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class ConsoleIO : IIOProvider
	{
		public IQuartetInfoProvider m_quartetInfo;
		private bool wasSet;
		Quarttet m_quarttet;

		public IQuartetInfoProvider QuartetInfo
		{
			get { return m_quartetInfo; }
			set
			{
				if (wasSet)
					throw new Exception("darf nur einmal gesetzt werden");
				m_quartetInfo = value;
				wasSet = true;
			}
		}
		public ConsoleIO(Quarttet p_quarttet)
		{
			m_quarttet = p_quarttet;

		}
		public void SetGameCase(GameCasesEnum p_case)
		{
			switch (p_case)
			{
				case GameCasesEnum.InitPlayer:
					WelcomeText();
					break;

				case GameCasesEnum.WelcomeTrumpf:
					WelcomeTrumpf();
					break;

				case GameCasesEnum.WelcomeClassic:
					WelcomeClassic();
					break;

				case GameCasesEnum.Home:
					WelcomeText();
					break;

				case GameCasesEnum.InputError:
					InputError();
					break;
				case GameCasesEnum.EingabeError:
					EingabeError();
					break;
				case GameCasesEnum.PlayerToAsk:
					PlayerToAsk();
					break;

				case GameCasesEnum.AskedPlayer:
					AskedPlayerPrint();
					break;

				case GameCasesEnum.PlayerListPrint:
					PlayerListPrint();
					break;
				case GameCasesEnum.CurrentPlayer:
					CurrentPlayerPrint();
					break;
				case GameCasesEnum.WinTheGame:
					WinTheGame();
					break;
				case GameCasesEnum.Draw:
					Unentschieden();
					break;
				case GameCasesEnum.Quarttet:
					QuarttetPrint();
					break;
				case GameCasesEnum.PrintHandCards:
					PrintHandCards();
					break;
				case GameCasesEnum.PlayerWonTheRound:
					PrintGiveCard();
					break;
				case GameCasesEnum.PlayerLoseTheRound:
					DontGiveTheCard();
					break;
				case GameCasesEnum.ShowFirstCard:
					ShowFirstCard();
					break;
				case GameCasesEnum.InputSelectQuarttet:
					SelectQuarttet();
					break;

					//Allgemeine Methoden versuchen zu schreiben statt eine für jeden Fall


			}
		}
		public int SelectQuarttet()
		{
			bool eingabeQuarttet = false;
			Console.WriteLine("Welcome to Quarttet, please select a Variant (1)TrumpfQuarttet or (2)ClassicQuarttet");
			int selectedQuarttetInput = int.Parse(Console.ReadLine());

			while (!eingabeQuarttet)
			{
				if (selectedQuarttetInput == 1)
				{
					TrumpfQuarttet quarttetTrumpf = new TrumpfQuarttet();
					quarttetTrumpf.SelectedIO = new ConsoleIO(quarttetTrumpf); //Indicar de q quarttet hablo
					quarttetTrumpf.Play();
					eingabeQuarttet = true;
				}
				else if (selectedQuarttetInput == 2)
				{
					ClassicQuarttet quarttetClassic = new ClassicQuarttet();
					quarttetClassic.SelectedIO = new ConsoleIO(quarttetClassic);
					quarttetClassic.Play();
					eingabeQuarttet = true;
				}
				else
				{
					Console.WriteLine("Input error, try again");
					eingabeQuarttet = false;
					selectedQuarttetInput = int.Parse(Console.ReadLine());
				}
			}
			return selectedQuarttetInput;
		}
		public void ShowFirstCard()
		{
			Console.ForegroundColor = ConsoleColor.Yellow;
			Console.WriteLine("->" + m_quarttet.CurrentPlayer.HandCards.First().IdentifierNameToString2());
			Console.ResetColor();
		}
		public void PrintGiveCard()
		{
			WriteOnScreen("Yes, take it!!!");
		}
		public void DontGiveTheCard()
		{
			WriteOnScreen("Nop, sorry!");
		}
		public void PrintHandCards()
		{
			foreach (Card cards in m_quarttet.CurrentPlayer.HandCards)
			{
				WriteOnScreen(cards.ToString());
			}
		}
		public void QuarttetPrint()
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

		public string InputPlayerName()
		{
			string playerName;
			do
			{
				Console.ForegroundColor = ConsoleColor.Red;
				Console.WriteLine("Enter the name of Player");
				Console.ResetColor();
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

		public void Unentschieden()
		{
			WriteOnScreen("Draw");
		}
		public void AskedPlayerPrint()
		{
			WriteOnScreen("Player " + m_quarttet.AskedPlayer.Name + " ");
		}
		public void WinTheGame()
		{
			WriteOnScreen("won the game");
		}
		public void PlayerListPrint()
		{
			Console.ForegroundColor = ConsoleColor.Blue;
			Console.WriteLine("Players: ");
			Console.ResetColor();
			foreach (Player player in m_quarttet.PlayerList)
			{
				if (player.Name != m_quarttet.CurrentPlayer.Name)
				{
					Console.WriteLine(player.Name);
				}
			}

		}
		public void CurrentPlayerPrint()
		{
			Console.ForegroundColor = ConsoleColor.Blue;
			Console.WriteLine("Player: " + m_quarttet.CurrentPlayer.Name);
			Console.ResetColor();
		}
		public void EingabeError()
		{
			WriteOnScreen("Try again, falsche input");
		}
		public void PlayerToAsk()
		{
			WriteOnScreen("Which Player do you want to ask? (Enter the number): ");
		}
		public void InputError()
		{
			WriteOnScreen("Input Error Try Again");
		}




		public void WriteOnScreen(string p_output)
		{
			Console.WriteLine(p_output);
		}

		public void WelcomeText()
		{
			WriteOnScreen("Welcome to the best game");
		}

		public void WelcomeTrumpf()
		{
			WriteOnScreen("Welcome to the Trumpf variant");

		}
		public void WelcomeClassic()
		{
			WriteOnScreen("Welcome to the Classic Variant");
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
				WriteOnScreen("Do you have this card? (Input: A1,.., H4)");
				identifierChoice = ReadUserInput().ToUpper();

			}
			while (!validInput);
			return identifierChoice;
		}
		public string InputValueOfCard()
		{
			string valueOfCard;
			bool validInput = false;
			Console.ForegroundColor = ConsoleColor.Red;
			WriteOnScreen("Which Value do you want to compare?: ");
			Console.ResetColor();
			valueOfCard = ReadUserInput().ToUpper();
			validInput = true;

			return valueOfCard;
		}

	
	}
}
