using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	internal class ClassicQuarttet : Quarttet
	{
		int C_QUARTTET_NUMBER = 4;
		List<Player> m_winnerList = new List<Player>();
		Player m_tmpWinner;
		public ClassicQuarttet(IIOProvider p_ioProvider)
		{
			IOProvider = p_ioProvider;
		}
		public override void Round()
		{	
			IOProvider.ShowHandPlayer(CurrentPlayer);
			m_askedPlayer = SelectPlayer();
			AskForCard(AskedPlayer);
			if (m_currentPlayer.HandCards.Count == 0)
			{
				m_winnerList.Add(m_currentPlayer);
				m_playerList.Remove(m_currentPlayer);
			}
		}
		public override void AskForCard(Player p_player)
		{
			bool hadCard = false;
			
			p_player = m_askedPlayer;
			string identifierToFind = IOProvider.SelectedSelectedIdentifier(m_askedPlayer);
			for (int i = 0; i < p_player.HandCards.Count; i++)
			{
				Card cardOfPlayer = m_askedPlayer.HandCards[i];
				if (cardOfPlayer.Identifier == identifierToFind)
				{
					m_askedPlayer.HandCards.Remove(cardOfPlayer);
					m_currentPlayer.HandCards.Add(cardOfPlayer);
					IOProvider.WinTheRound();
					IsQuarttet(m_currentPlayer);
					hadCard = true;
					break;
				}
			}
			if (!hadCard)
			{
				IOProvider.LoseTheRound();
				m_currentPlayer = m_askedPlayer;
			}
		}
		public override Player GetWinner()
		{
			foreach (Player winPlayerOfTheList in m_winnerList)
			{
				if (m_tmpWinner == null)
				{
					m_tmpWinner = winPlayerOfTheList;
				}
				else
				{
					if (winPlayerOfTheList.QuarttetCountFromPlayer > m_tmpWinner.QuarttetCountFromPlayer)
					{
						m_tmpWinner = winPlayerOfTheList;
					}
				}
			}
			return m_tmpWinner;
		}
		public bool IsQuarttet(Player p_player)
		{
			bool isQuarttetOn = false;
			int counter = 0;
			List<Card> discardCardQuarttet = new List<Card>();
			foreach (string cardValues in m_autoDeck.ValueOfCard)
			{
				foreach (Card cardToCheck in p_player.HandCards)
				{
					if (cardValues == cardToCheck.Identifier.Substring(0, 1))
					{
						counter++;
						discardCardQuarttet.Add(cardToCheck);
					}
				}
				if (counter == C_QUARTTET_NUMBER)
				{
					for (int i = 0; i < discardCardQuarttet.Count; i++)
					{
						p_player.HandCards.Remove(discardCardQuarttet.ElementAt(i));
					}
					p_player.QuarttetCountFromPlayer++;
					IOProvider.IsQuarttet();
					isQuarttetOn = true;
				}
				counter = 0;
				discardCardQuarttet.Clear();
			}
			return isQuarttetOn;
		}
		public override void StarGameForm()
		{
			IOProvider.ShowHandPlayer(CurrentPlayer);
			m_askedPlayer = SelectPlayer();

			AskForCard(AskedPlayer);
			if (m_currentPlayer.HandCards.Count == 0)
			{
				m_winnerList.Add(m_currentPlayer);
				m_playerList.Remove(m_currentPlayer);
			}

		}
	}
}
