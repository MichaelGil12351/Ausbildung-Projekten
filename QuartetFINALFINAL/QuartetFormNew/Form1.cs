using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Runtime.Remoting.Messaging;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using QuartetBackend;
using static QuartetBackend.Quarttet;

namespace QuartetFormNew
{
	public partial class Form1 : Form , IIOProvider
	{
		//IQuarttet classicQuartet = Quarttet.GetInstance(Quarttet.QuartetType.Classic, IIOProvider p_ioProvider);
		
		public GameCases CurrentGameState { get; set; }
		List<IUserControl> UCControl { get; set; } = new List<IUserControl>();
		public Form1()
		{
			
			InitializeComponent();
			InitUCControl();
			//ShowUserControl(configurationCtrl1);
			//InitQuartet();
		}

		private void InitUCControl()
		{
			UCControl.Add(configurationCtrl1);
			UCControl.Add(gameClassicCtrl1);
			foreach(IUserControl userControl in UCControl)
			{
				userControl.SelectedIO = this;
			}
		}
		//void InitQuartet()
		//{
		//	classicQuartet.PlayerCount = configurationCtrl1.m_playerCount;
		//}

		//public void SetGameVariant(GameCases p_state)
		//{
		//	CurrentGameState = p_state;
		//	switch (p_state)
		//	{
		//		//case GameCases.None:
		//		//	ucHomeScreen1.BringToFront();
		//		//	break;
		//		case GameCases.PlayScreenQuarttet:
		//			btnPlayQuartet();
		//			break;
		//		case GameCases.PlayerName:
		//			GetPlayerName(0);
		//			break;
		//		case GameCases.PlayerCards:
		//			ShowCardsOfPlayers();
		//			break;
		//		case GameCases.Round:
		//			Round();
		//			break;
		//	}
		//}
		//void btnPlayQuartet()
		//{
		//	ShowUserControl(gameClassicCtrl1);
		//	gameClassicCtrl1.InitLabels(configurationCtrl1.GetNumberOfPlayer());
		//	CreatePlayer();
		//	classicQuartet.CurrentPlayer = classicQuartet.PlayerList[0];
		//	gameClassicCtrl1.PutNameOfPlayers(configurationCtrl1.GetNumberOfPlayer());
		//	gameClassicCtrl1.AddPlayerToBox();
		//	gameClassicCtrl1.GetNameOfCurrentPlayer();
		//	Preparation();
		//	GetWinner();
		//}

		//void Preparation()
		//{
		//	gameClassicCtrl1.GetHandCardsCount(configurationCtrl1.GetNumberOfPlayer());
		//	classicQuartet.CurrentPlayer.HandCards.ToString();
		//	CardsOfCurrentPlayerShow();
			
		//}

		//void GetWinner()
		//{
			
		//}
		//void Round()
		//{		
		//		Preparation();
		//		classicQuartet.AskedPlayer = GetAskedPlayer();
		//		//classicQuartet.CurrentPlayer = classicQuartet.AskedPlayer;
		//		gameClassicCtrl1.CleanBoxCurrentPlayerCard();
		//		gameClassicCtrl1.CleancBoxPlayersName();
		//		gameClassicCtrl1.CleanNameOfCurrentPlayer();
		//		CardsOfCurrentPlayerShow();
				
		//		gameClassicCtrl1.AddPlayerToBox();
		//		AskForCard();
		//		gameClassicCtrl1.GetHandCardsCount(configurationCtrl1.GetNumberOfPlayer());
		//		gameClassicCtrl1.GetNameOfCurrentPlayer();
		//}

		//void CheckIdentifier()
		//{
			
		//}
		//Player GetAskedPlayer()
		//{
		//	return gameClassicCtrl1.PlayerToAskList.ElementAt(gameClassicCtrl1.GetIndexSelectedPlayer());
		//}

		//void CreatePlayer()
		//{
		//	classicQuartet.m_autoDeck.InitDeck();
		//	classicQuartet.m_autoDeck.Shuffle();
		//	int numberOfCardsForEachPlayer = classicQuartet.m_autoDeck.GetSizeOfDeck() / configurationCtrl1.GetNumberOfPlayer();
		//	Player player;
		//	for (int i = 0; i < configurationCtrl1.GetNumberOfPlayer(); i++)
		//	{
		//		classicQuartet.PlayerList.Add(player =new Player(configurationCtrl1.GetNameOfPlayer()[i]));
		//		player.GetCards(numberOfCardsForEachPlayer, classicQuartet.m_autoDeck.CardsOfDeck);
		//	}
		//	gameClassicCtrl1.ShowCardOfPlayersUC();
		//}
		//public void ShowUserControl(UserControl p_control)
		//{
		//	// make the UControls not visible
		//	configurationCtrl1.Visible = false;
		//	gameClassicCtrl1.Visible = false;
		//	//ucHomeScreen1.Visible = false;
		//	// Show the selected UControl
		//	p_control.Visible = true;
		//	// Ajustar el tamaño del formulario al tamaño del UserControl
		//	this.ClientSize = new Size(p_control.Width, p_control.Height);
		//}
		//public int GetNumberOfPlayer()
		//{
		//	return configurationCtrl1.m_playerCount;
		//}

		//public int GetHandCardsPlayer(int p_index)
		//{
		//	return classicQuartet.PlayerList[p_index].HandCards.Count;
		//}

		//public string GetPlayerName(int p_index)
		//{
		//	return classicQuartet.PlayerList[p_index].Name;
		//}
		//public void  ShowCardsOfPlayers()
		//{
		//	List<string> cardsList = new List<string>();
		//	foreach(Player player in classicQuartet.PlayerList)
		//	{
		//		foreach (Card card in player.HandCards)
		//		{

		//			cardsList.Add(card.ToString());
		//		}
		//	}
		//	//return cardsList.ToString();
		//}
		//public string ShowCardsOfPlayersx()
		//{
			
		//	List<string> cardsList = new List<string>();
			
		//	foreach (Player player in classicQuartet.PlayerList)
		//	{
		//		foreach (Card card in player.HandCards)
		//		{
		//			/* UC Card muss hier implementieren werden! */
					
		//		}
				
		//	}
		//	return cardsList.ToString();
		//}
		//public void AskForCard()
		//{
		//	bool hadCard = false;
		//	string identifierToFind = gameClassicCtrl1.getIdentifier();

		//	for (int i = 0; i < classicQuartet.AskedPlayer.HandCards.Count; i++)
		//	{
		//		Card cardOfPlayer = classicQuartet.AskedPlayer.HandCards[i];
		//		if (cardOfPlayer.Identifier == identifierToFind)
		//		{
		//			classicQuartet.AskedPlayer.HandCards.Remove(cardOfPlayer);
		//			classicQuartet.CurrentPlayer.HandCards.Add(cardOfPlayer);
		//			classicQuartet.CurrentPlayer = classicQuartet.CurrentPlayer;
		//			hadCard = true;
		//			MessageBox.Show("yes");

		//			break;
		//		}

		//	}
		//	if (!hadCard)
		//	{
		//		MessageBox.Show("no");
		//		classicQuartet.CurrentPlayer = classicQuartet.AskedPlayer;
		//	}
			
		//}
		//public void CardsOfCurrentPlayerShow()
		//{

		//	foreach (Card cards in classicQuartet.CurrentPlayer.HandCards)
		//	{
		//		gameClassicCtrl1.AddToGBox(cards.ToString());
		//	}
		//}

		//public List<String> GetNameOfPlayerList()
		//{
		//	return configurationCtrl1.GetNameOfPlayer();
		//}

		//public string GetCurrentPlayerName()
		//{
		//	return classicQuartet.CurrentPlayer.Name;
		//}

		//public List<Player> GetPlayerList()
		//{
		//	return classicQuartet.PlayerList;
		//}

		//public Player GetCurrentPlayer()
		//{
		//	return classicQuartet.CurrentPlayer;
		//}

		public void WinTheRound()
		{
			throw new NotImplementedException();
		}

		public void ErrorCurrentPlayerAsking()
		{
			throw new NotImplementedException();
		}

		public void LoseTheRound()
		{
			throw new NotImplementedException();
		}

		public int InputPlayerCount()
		{
			return configurationCtrl1.GetNumberOfPlayer();
		}

		public string InputPlayerName()
		{
			throw new NotImplementedException();
		}

		public string InputIdentifierChoice()
		{
			throw new NotImplementedException();
		}

		public string InputValueOfCard()
		{
			throw new NotImplementedException();
		}

		public int InputWhichPlayerToAsk()
		{
			throw new NotImplementedException();
		}

		public void ShowPlayerList(List<Player> p_playerList)
		{
			throw new NotImplementedException();
		}

		public void ShowHandPlayer(Player p_player)
		{
			throw new NotImplementedException();
		}

		public string SelectedSelectedIdentifier(Player p_player)
		{
			throw new NotImplementedException();
		}

		public void IsQuarttet()
		{
			throw new NotImplementedException();
		}

		public void ErrorLetterWhenNumber()
		{
			throw new NotImplementedException();
		}
		//public List<Player> GetPlayerListx()
		//{
		//	//return configurationCtrl1.GetNumberOfPlayer();
		//}
	}
}

