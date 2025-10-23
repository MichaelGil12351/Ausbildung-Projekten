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

namespace QuarttetForm
{
	public partial class ClassicGameCtrl : UserControl , IUserControl
	{
		public IIOProvider SelectedIO { get; set; }
		public List<Label> m_labelListNameOfPlayers = new List<Label>();
		public List<Label> m_labelListNameOfCardsofPlayers = new List<Label>();
		public ClassicGameCtrl()
		{
			InitializeComponent();
			DisplayNameOfPlayers();
		}
		void DisplayNameOfPlayers()
		{
			m_labelListNameOfPlayers.Add(lblNamePlayerOne);
			m_labelListNameOfPlayers.Add(lblNamePlayerTwo);
			m_labelListNameOfPlayers.Add(lblNamePlayerThree);
			m_labelListNameOfPlayers.Add(lblNamePlayerFour);

			m_labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerOne);
			m_labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerTwo);
			m_labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerThree);
			m_labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerFour);
		}
		public void AddPlayerToBox(List<Player> players)
		{
			foreach (Player player in players)
			{
				cBoxNameOfPlayers.Items.Add(player.Name);
			}
			
		}
		public string GetNameOfCurrentPlayer()
		{
			return lblCurrentPlayer.Text += "The Current Player is: " + SelectedIO.QuartetInfo.GetCurrentPlayer().Name;
		}
		public void CleanNameOfCurrentPlayer()
		{
			lblCurrentPlayer.Text = string.Empty;
		}
		private void btnOK_Click(object sender, EventArgs e)
		{
			SelectedIO.SetGameState(GameCases.Round);
		}
		
		public void InitLabels(int p_numIndex)
		{
			if (p_numIndex.Equals(2))
			{
				gBoxPlyOne.Visible = true;
				gBoxPlyTwo.Visible = true;
				gBoxPlyThree.Visible = false;
				gBoxPlyFour.Visible = false;


			}
			else if (p_numIndex.Equals(3))
			{
				gBoxPlyOne.Visible = true;
				gBoxPlyTwo.Visible = true;
				gBoxPlyThree.Visible = true;
				gBoxPlyFour.Visible = false;
			}
			else if (p_numIndex.Equals(4))
			{
				gBoxPlyOne.Visible = true;
				gBoxPlyTwo.Visible = true;
				gBoxPlyThree.Visible = true;
				gBoxPlyFour.Visible = true;
			}
		}
		public void PutNameOfPlayers(int p_index, List<string> nameOfPlayer)
		{
			for (int i = 0; i < p_index; i++)
			{
				m_labelListNameOfPlayers[i].Text = "Player: " + nameOfPlayer[i];
			}
		}
		public void ShowCardOfCurrentPlayer(int p_index)
		{
			gBoxCardsOfCurrentPlayer.Text = "The Cards of Current Player are: ";
			for (int i = 0; i < p_index; i++)
			{
				gBoxCardsOfCurrentPlayer.Text += "\n" + SelectedIO.QuartetInfo.GetCurrentPlayer().HandCards[i].Identifier;
			}
		}
		public void PutHandCardsCount(int p_index,List<Player> playerList)
		{
			for (int i = 0; i < p_index; i++)
			{
				m_labelListNameOfCardsofPlayers[i].Text = "Number Of Cards: " + playerList[i].HandCards.Count;
			}
		}
		public void CleancBoxPlayersName()
		{
			cBoxNameOfPlayers.Items.Clear();
		}
		public void CleanBoxCurrentPlayerCard()
		{
			gBoxCardsOfCurrentPlayer.Text = string.Empty;
		}

		public string getIdentifier()
		{
			return txtIdentifier.Text;
		}
		public int getSelectedPlayerIdx()
		{
			return cBoxNameOfPlayers.SelectedIndex;
		}

		public void PutWelcomeText(ConfigurationChoice.Variant variant)
		{
			lblWelcomeText.Text = "Welcome to the variant " + variant;
		}
		private void ClassicGameCtrl_Load(object sender, EventArgs e)
		{

		}
	}
}
