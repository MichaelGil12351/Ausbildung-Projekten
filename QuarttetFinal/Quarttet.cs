using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public abstract class Quarttet : IQuarttet
	{
		public int PlayerCount { get; set; }
		public IIOProvider? SelectedIO { get; set; }
		public int m_numOfPlayer;
		protected List<DeckBase>? DeckList { get; set; }
		protected AutoDeck m_autoDeck = new AutoDeck();
		protected List<Player> m_playerList = new List<Player>();
		//protected List<Card> m_pileCards = new List<Card>();
		protected List<Card> m_listCards = new List<Card>();
		protected Player? m_currentPlayer;
		protected Player? m_askedPlayer;
		public List<Player> PlayerList { get { return m_playerList; } }
		public List<Card> ListCards { get { return m_listCards; } }
		public Player CurrentPlayer { get { return m_currentPlayer; } }
		public Player AskedPlayer { get { return m_askedPlayer; } }


		public void InitPlayer()
		{

			PlayerCount = SelectedIO.InputPlayerCount();
			for (int i = 1; i <= PlayerCount; i++)
			{
				string playerName = SelectedIO.InputPlayerName();
				m_playerList.Add(new Player(playerName));
			}
		}
		public abstract void AskForCard();
		public void StartGame()
		{
			m_currentPlayer = m_playerList[0];
			while (!(m_currentPlayer.HandCards == null))
			{
				Round();
			}
			GetWinner();
			
		}

		public void PreparationOfGame()
		{
			//test2();
			m_autoDeck.InitDeckTrumpf();
			m_autoDeck.Shuffle();
			m_numOfPlayer = SelectedIO.InputPlayerCount();
			int numberOfCardsForEachPlayer = m_autoDeck.GetSizeOfDeck() / m_numOfPlayer;



			for (int i = 0; i < m_numOfPlayer; i++)
			{
				string nameOfPlayer = SelectedIO.InputPlayerName();
				Player quarttetPlayer = new Player(nameOfPlayer);
				m_playerList.Add(quarttetPlayer);
				quarttetPlayer.GetCards(numberOfCardsForEachPlayer, m_autoDeck.CardsOfDeck);
			}
		}




		public abstract void Round();
		public void Play()
		{
			SelectedIO.SetGameCase(WelcomeQuarttet());
			PreparationOfGame();
			StartGame();
		}

		protected abstract GameCasesEnum WelcomeQuarttet();

		public abstract Player GetWinner();
		public Player SelectPlayer()
		{
			bool validInput = false;
			int indexSelectedPlayer = 0;
			SelectedIO.SetGameCase(GameCasesEnum.PlayerListPrint);
			while (!validInput)
			{
				bool isInputALetter = false;
				while (!isInputALetter)
					try
					{
						indexSelectedPlayer = SelectedIO.InputWhichPlayerToAsk() - 1;
						isInputALetter = true;
					}
					catch (FormatException)
					{
						isInputALetter = false;
					}
				if (indexSelectedPlayer < 0 || indexSelectedPlayer > m_numOfPlayer)
				{
					SelectedIO.SetGameCase(GameCasesEnum.EingabeError);
					continue;
				}
				else if (m_playerList.ElementAt(indexSelectedPlayer) == m_currentPlayer)
				{
					SelectedIO.SetGameCase(GameCasesEnum.InputError);
				}
				else
				{
					validInput = true;
				}
			}
			return m_playerList.ElementAt(indexSelectedPlayer);
		}
	}
}
