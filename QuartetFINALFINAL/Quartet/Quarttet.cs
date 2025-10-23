
using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Runtime.Remoting.Channels;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public abstract class Quarttet : IQuarttet
	{
		public enum QuartetType
		{
			Classic,
			Trump,
		}
		public static IQuarttet GetInstance(QuartetType p_type, IIOProvider p_ioProvider)
		{
			switch (p_type)
			{
				case QuartetType.Classic:
					return new ClassicQuarttet(p_ioProvider);
				case QuartetType.Trump:
					return new TrumpfQuarttet(p_ioProvider);
				default:
					throw new NotImplementedException(")");
			}
		}
		public int PlayerCount { get; set; }
		public IIOProvider IOProvider { get; set; }
		protected AutoDeck m_autoDeck = new AutoDeck();
		protected List<Player> m_playerList = new List<Player>();
		protected List<Card> m_pileCards = new List<Card>();
		protected Player m_currentPlayer;
		protected Player m_askedPlayer;
		public List<Player> PlayerList { get { return m_playerList; } set { m_playerList = value; } }
		public Player CurrentPlayer { get { return m_currentPlayer; } set { m_currentPlayer = value; } }
		public Player AskedPlayer { get { return m_askedPlayer; } set { m_askedPlayer = value; } }

		public void PreparationOfGame()
		{
			m_autoDeck.InitDeckTrumpf();
			m_autoDeck.Shuffle();
			PlayerCount = IOProvider.InputPlayerCount();
			int numberOfCardsForEachPlayer = m_autoDeck.GetSizeOfDeck() / PlayerCount;
			for (int i = 0; i < PlayerCount; i++)
			{
				Player quarttetPlayer = new Player(IOProvider.InputPlayerName(i));
				m_playerList.Add(quarttetPlayer);
				quarttetPlayer.GetCards(numberOfCardsForEachPlayer, m_autoDeck.CardsOfDeck);
			}
			m_currentPlayer = m_playerList[0];
			IOProvider.InputHandCardsPlayerCount(m_playerList);
		}

		public void StartGame()
		{
			m_currentPlayer = m_playerList[0];
			while (!(m_currentPlayer.HandCards == null))
			{
				Round();
			}
			GetWinner();
		}
		public void PrePlay()
		{
			PreparationOfGame();
		}
		public void Play()
		{
			StartGame();
		}
		public abstract void Round();
		public abstract Player GetWinner();
		public Player SelectPlayer()
		{
			bool validInput = false;
			int indexSelectedPlayer = 0;
			IOProvider.ShowPlayerList(PlayerListWithOutCurrentPlayer());
			while (!validInput)
			{
				bool isInputALetter = false;
				while (!isInputALetter)
					try
					{
						indexSelectedPlayer = IOProvider.InputWhichPlayerToAsk();
						isInputALetter = true;
					}
					catch (FormatException)
					{
						IOProvider.ErrorLetterWhenNumber();
						isInputALetter = false;
					}
				if (indexSelectedPlayer < 0 || indexSelectedPlayer > PlayerCount)
				{
					
					continue;
				}
				else if (m_playerList.ElementAt(indexSelectedPlayer) == m_currentPlayer)
				{
					IOProvider.ErrorCurrentPlayerAsking();
					break;
				}
				else if(indexSelectedPlayer > PlayerCount)
				{
					IOProvider.ErrorCurrentPlayerAsking();
					continue;
				}
				else
				{
					validInput = true;
				}
			}
			return m_playerList.ElementAt(indexSelectedPlayer);
		}
		public abstract void AskForCard(Player p_player);

		public List<Player> PlayerListWithOutCurrentPlayer()
		{
			List<Player> newList = PlayerList.ToList();
			newList.Remove(m_currentPlayer);
			return newList;
		}
		List<Player> IQuartetInfo.GetPlayerList()
		{
			return PlayerList;
		}
		Player IQuartetInfo.GetCurrentPlayer()
		{
			return m_currentPlayer;
		}

		 List<Player> IQuartetInfo.GetPlayersWithOutCurrentPlayer()
		{
			return PlayerListWithOutCurrentPlayer(); ;
		}

		public abstract void StarGameForm();
	}
}
