using QuartetBackend;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using static System.Windows.Forms.VisualStyles.VisualStyleElement.StartPanel;

namespace QuarttetForm
{
	public partial class Form1 : Form, IIOProvider, IUserControl
	{
		IQuarttet m_quarttet;
		List<Player> m_playerToAskList = new List<Player>();
		List<IUserControl> UCControl { get; set; } = new List<IUserControl>();
		public GameCases CurrentGameState { get; set; }
		public IIOProvider SelectedIO { get; set; }
		public IQuartetInfo QuartetInfo { get; set; }
		public Form1()
		{
			InitializeComponent();
			InitUCControl();
			ShowUserControl(configurationCtrl);
			SelectedIO = this;
			
		}
		private void InitQuartet()
		{
			Quarttet.QuartetType playerChoise = Quarttet.QuartetType.Classic;
			switch (configurationCtrl.GetVariant())
			{
				case ConfigurationChoice.Variant.Classic:
					playerChoise = Quarttet.QuartetType.Classic;
					break;
				case ConfigurationChoice.Variant.Trumpf:
					playerChoise = Quarttet.QuartetType.Trump;
					break;
				default:
					throw new ArgumentException("");
			}
			m_quarttet = Quarttet.GetInstance(playerChoise, SelectedIO);
			QuartetInfo = m_quarttet;
		}

		private ConfigurationChoice.DeckChoice GetDeckChoice()
		{
			return configurationCtrl.GetDeck();
		}
		private void InitUCControl()
		{
			UCControl.Add(configurationCtrl);
			UCControl.Add(classicGameCtrl);
			foreach (IUserControl userControl in UCControl)
			{
				userControl.SelectedIO = this;
				
			}
		}
		public void ShowUserControl(UserControl p_control)
		{
			// make the UControls not visible
			configurationCtrl.Visible = false;
			classicGameCtrl.Visible = false;
			//ucHomeScreen1.Visible = false;
			// Show the selected UControl
			p_control.Visible = true;
			// große anpassen
			this.ClientSize = new Size(p_control.Width, p_control.Height);
		}
		public void ErrorCurrentPlayerAsking()
		{
			MessageBox.Show("Error, you cant ask yourself bro");
		}

		public void ErrorLetterWhenNumber()
		{
			MessageBox.Show("Error, put a number not a letter");
		}
		public int InputPlayerCount()
		{
			return configurationCtrl.GetNumberOfPlayer();
		}

		public string InputPlayerName(int playerIdx)
		{
			return configurationCtrl.GetNameOfPlayer()[playerIdx]; 
		}
		public int InputWhichPlayerToAsk() 
		{
			return classicGameCtrl.getSelectedPlayerIdx();
		}

		public void LoseTheRound()
		{
			MessageBox.Show("Ne, I dont have") ;
		}

		public void IsQuarttet()
		{
			MessageBox.Show("Quarttet");
		}

		public string SelectedSelectedIdentifier(Player p_player) /* el eingabe del identifier*/
		{
			return classicGameCtrl.getIdentifier();
		}

		public void ShowHandPlayer(Player p_player) /* Die Karten CurrentPlayer zeigen*/
		{
			classicGameCtrl.ShowCardOfCurrentPlayer(p_player.HandCards.Count);
		}

		public  List<Card> HandCardsx(Player p_player) 
		{
			return p_player.HandCards;
		}
		public void ShowPlayerList(List<Player> p_playerList) 
		{
			classicGameCtrl.AddPlayerToBox(p_playerList);
		}

		public void WinTheRound()
		{
			MessageBox.Show("Yes I have the card bro");
		}

		public void SetGameState(GameCases p_state)
		{
			CurrentGameState = p_state;
			switch(p_state)
			{
				
				case GameCases.Play:
					PreparationOfGameForm();
					break;
				case GameCases.Round:
					RoundForm();
					break;
			}
		}
		void PreparationOfClassicQuarttetCtrl()
		{
			int numIndex = PlayerCount();
			classicGameCtrl.InitLabels(numIndex);
			classicGameCtrl.PutNameOfPlayers(numIndex, configurationCtrl.GetNameOfPlayer());
			classicGameCtrl.PutHandCardsCount(numIndex, SelectedIO.QuartetInfo.GetPlayerList());
			classicGameCtrl.GetNameOfCurrentPlayer();
			classicGameCtrl.AddPlayerToBox(SelectedIO.QuartetInfo.GetPlayersWithOutCurrentPlayer());
			classicGameCtrl.ShowCardOfCurrentPlayer(SelectedIO.QuartetInfo.GetCurrentPlayer().HandCards.Count);
		}
		private void PreparationOfGameForm() /*vorbereitung von classicGameChoice!! not Play */
		{
			InitQuartet();
			GetDeckChoice();
			InputWelcomeText();
			m_quarttet.PrePlay();
			PreparationOfClassicQuarttetCtrl();
			ShowUserControl(classicGameCtrl);
		}
		private void RoundForm()
		{
			m_quarttet.StarGameForm();
			classicGameCtrl.CleanBoxCurrentPlayerCard();
			classicGameCtrl.CleancBoxPlayersName();
			classicGameCtrl.CleanNameOfCurrentPlayer();
			PreparationOfClassicQuarttetCtrl();
		}
		public int PlayerCount()
		{
			return configurationCtrl.m_playerCount;
		}
		public void InputHandCardsPlayerCount(List<Player> playerList)
		{
			classicGameCtrl.PutHandCardsCount(PlayerCount(),playerList);
		}

		public void InputWelcomeText()
		{
			classicGameCtrl.PutWelcomeText(configurationCtrl.GetVariant());
		}
		public string InputIdentifierChoice()
		{
			throw new NotSupportedException(); /* wichtig */
		}
		public string InputValueOfCard()
		{/* Erweiterung für die Trump Variant*/
			throw new NotSupportedException();
		}
	}
}
