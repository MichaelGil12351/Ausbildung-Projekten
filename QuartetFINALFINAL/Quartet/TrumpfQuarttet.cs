using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	internal class TrumpfQuarttet : Quarttet
	{
		List<Player> m_winnerList = new List<Player>();

		public TrumpfQuarttet(IIOProvider p_ioProvider)
		{
			IOProvider = p_ioProvider;
		}

		public override void Round()
		{

			//SelectedIO.SetGameVariant(GameCasesChoice.CurrentPlayer);
			//SelectedIO.SetGameVariant(GameCasesChoice.ShowFirstCard);
			//AskForCard();

			if (m_currentPlayer.HandCards.Count == 0)
			{
				m_winnerList.Add(m_currentPlayer);
				m_playerList.Remove(m_currentPlayer);
			}
		}
		public  override void AskForCard(Player p_player)
		{
			Card cardOfCurrentPlayer = CurrentPlayer.HandCards.First();
			string selectedIdentifierFromPlayer = null;
			//SelectedIO.InputValueOfCard()
			int valueToCompare = 0;
			foreach (var categoryValue in cardOfCurrentPlayer.CategoryList)
			{
				if (selectedIdentifierFromPlayer == categoryValue.Name)
				{
					valueToCompare = categoryValue.Value;
					break;
				}

			}
			p_player = SelectPlayer();
			Card cardToCompare = m_askedPlayer.HandCards.First();
			foreach (var categoryValueAskedPlayer in cardToCompare.CategoryList)
			{
				if (selectedIdentifierFromPlayer == categoryValueAskedPlayer.Name)
				{
					if (valueToCompare > categoryValueAskedPlayer.Value)
					{
						//SelectedIO.SetGameVariant(GameCasesChoice.CurrentPlayer);
						//SelectedIO.SetGameVariant(GameCasesChoice.WinTheGame);
						m_currentPlayer.HandCards.Remove(cardOfCurrentPlayer);
						m_currentPlayer.HandCards.Add(cardToCompare);
						m_askedPlayer.HandCards.Remove(cardToCompare);
						m_currentPlayer.HandCards.Add(cardOfCurrentPlayer);
					}
					else if (valueToCompare == categoryValueAskedPlayer.Value)
					{
						//SelectedIO.SetGameVariant(GameCasesChoice.Draw);
					}
					else
					{
						//SelectedIO.SetGameVariant(GameCasesChoice.AskedPlayer);
						//SelectedIO.SetGameVariant(GameCasesChoice.WinTheGame);
						m_currentPlayer = m_askedPlayer;
					}
				}
			}
		}

		public override Player GetWinner()
		{/* Get the winer of the round*/
			throw new NotImplementedException();
		}

		public override void StarGameForm()
		{ /*  Round For Windows Form*/
			throw new NotImplementedException();
		}









	}
}
