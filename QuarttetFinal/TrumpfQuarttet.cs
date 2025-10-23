using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class TrumpfQuarttet : Quarttet
	{
		
		List<Player> m_winnerList = new List<Player>();

		public override void Round()
		{

			SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
			SelectedIO.SetGameCase(GameCasesEnum.ShowFirstCard);
			AskForCard();

			if (m_currentPlayer.HandCards.Count == 0)
			{
				m_winnerList.Add(m_currentPlayer);
				m_playerList.Remove(m_currentPlayer);
			}
		}
		public override void AskForCard()
		{
			Card cardOfCurrentPlayer = CurrentPlayer.HandCards.First();
			string selectedIdentifierFromPlayer = SelectedIO.InputValueOfCard();
			int valueToCompare = 0;
			foreach (var categoryValue in cardOfCurrentPlayer.CategoryList)
			{
				if (selectedIdentifierFromPlayer == categoryValue.Name)
				{
					valueToCompare = categoryValue.Value;
					break;
				}

			}
			m_askedPlayer = SelectPlayer();
			Card cardToCompare = m_askedPlayer.HandCards.First();
			foreach (var categoryValueAskedPlayer in cardToCompare.CategoryList)
			{
				if (selectedIdentifierFromPlayer == categoryValueAskedPlayer.Name)
				{
					if (valueToCompare > categoryValueAskedPlayer.Value)
					{
						SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
						SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
						m_currentPlayer.HandCards.Remove(cardOfCurrentPlayer);
						m_currentPlayer.HandCards.Add(cardToCompare);
						m_askedPlayer.HandCards.Remove(cardToCompare);
						m_currentPlayer.HandCards.Add(cardOfCurrentPlayer);
					}
					else if (valueToCompare == categoryValueAskedPlayer.Value)
					{
						SelectedIO.SetGameCase(GameCasesEnum.Draw);
					}
					else
					{
						SelectedIO.SetGameCase(GameCasesEnum.AskedPlayer);
						SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
						m_currentPlayer = m_askedPlayer;
					}
				}
			}
		}

		public override Player GetWinner()
		{
			throw new NotImplementedException();
		}

		protected override GameCasesEnum WelcomeQuarttet()
		{
			return GameCasesEnum.WelcomeTrumpf;
		}
	}



}

