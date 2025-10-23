using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{

	public class ClassicQuarttet : Quarttet
	{
		int C_QUARTTET_NUMBER = 4;
		List<Player> m_winnerList = new List<Player>();
		Player? m_tmpWinner;
		public void starGame()
		{
			Play();
		}


		public override void Round()
		{

			SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
			ShowHandPlayer();
			m_askedPlayer = SelectPlayer();
			AskForCard();

			if (m_currentPlayer.HandCards.Count == 0)
			{
				m_winnerList.Add(m_currentPlayer);
				m_playerList.Remove(m_currentPlayer);
			}
		}



		public void ShowHandPlayer()
		{
			SelectedIO.SetGameCase(GameCasesEnum.PrintHandCards);
		}

		public override void AskForCard()
		{
			bool hadCard = false;
			string identifierToFind = SelectedIO.InputIdentifierChoice();
			for (int i = 0; i < m_askedPlayer.HandCards.Count; i++)
			{
				Card cardOfPlayer = m_askedPlayer.HandCards[i];
				if (cardOfPlayer.Identifier == identifierToFind)
				{
					m_askedPlayer.HandCards.Remove(cardOfPlayer);
					m_currentPlayer.HandCards.Add(cardOfPlayer);
					SelectedIO.SetGameCase(GameCasesEnum.PlayerWonTheRound);
					IsQuarttet(m_currentPlayer);
					hadCard = true;
					break;
				}

			}
			if (!hadCard)
			{
				SelectedIO.SetGameCase(GameCasesEnum.PlayerLoseTheRound);
				m_currentPlayer = m_askedPlayer;
			}
		}
		public override Player GetWinner()
		{
			foreach (Player winPlayerOfTheList in m_winnerList)
			{
				SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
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
					SelectedIO.SetGameCase(GameCasesEnum.Quarttet);
					isQuarttetOn = true;

				}
				counter = 0;
				discardCardQuarttet.Clear();
			}
			return isQuarttetOn;
		}

		protected override GameCasesEnum WelcomeQuarttet()
		{
			return GameCasesEnum.WelcomeClassic;
		}


	}

}
