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
using System.Windows.Forms.VisualStyles;

namespace QuartetFormNew
{
	public partial class GameClassicCtrl : UserControl
	{
		public IIOProvider SelectedIO { get; set; }
		public List<Label> labelListNameOfPlayers = new List<Label>();
		public List<Label> labelListNameOfCardsofPlayers = new List<Label>();
		public List<Player> m_playerToAskList = new List<Player>();
		public List<Player >PlayerToAskList { get { return m_playerToAskList; }}


		void DisplayNameOfPlayers()
		{
			labelListNameOfPlayers.Add(lblNamePlayerOne);
			labelListNameOfPlayers.Add(lblNamePlayerTwo);
			labelListNameOfPlayers.Add(lblNamePlayerThree);
			labelListNameOfPlayers.Add(lblNamePlayerFour);

			labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerOne);
			labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerTwo);
			labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerThree);
			labelListNameOfCardsofPlayers.Add(lblNumOfCardsPlayerFour);
		}
		public GameClassicCtrl()
		{
			InitializeComponent();
			DisplayNameOfPlayers();
		}

		public void AddPlayerToBox()
		{
			

			m_playerToAskList = SelectedIO.GetPlayerList().ToList();
			m_playerToAskList.Remove(SelectedIO.GetCurrentPlayer());
			foreach (Player player in m_playerToAskList)
			{

				cBoxNameOfPlayers.Items.Add(player.Name);
			}
			//cBoxNameOfPlayers.Items.Remove(SelectedIO.GetCurrentPlayer());
		}

		public string InputIdentifierChoice()
		{
			return txtIdentifier.Text.ToUpper();
		}
		public string GetNameOfCurrentPlayer()
		{
			return  lblCurrentPlayer.Text += "The Current Player is: "+SelectedIO.GetCurrentPlayerName();
		}
		public void CleanNameOfCurrentPlayer()
		{
			lblCurrentPlayer.Text = string.Empty;
		}
		public int GetIndexSelectedPlayer()
		{
			return cBoxNameOfPlayers.SelectedIndex;	
		}

		private void btnOK_Click(object sender, EventArgs e)
		{
			SelectedIO.SetGameVariant(GameCases.Round);
		}
		private void label1_Click(object sender, EventArgs e)
		{

		}
		private void gBoxPlyThree_Enter(object sender, EventArgs e)
		{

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
		public void PutNameOfPlayers(int p_index)
		{
			for (int i = 0; i < p_index; i++)
			{
				labelListNameOfPlayers[i].Text = "Player: " + SelectedIO.GetPlayerName(i);
			}
		}
		public void ShowCardOfPlayersUC()
		{
			for(int i = 0;i < 4;i++)
			{
				labelListNameOfCardsofPlayers[i].Text = SelectedIO.ShowCardsOfPlayersx();
			}
			
		}

		public void GetHandCardsCount(int p_index)
		{
			for (int i = 0; i < p_index; i++)
			{
				labelListNameOfCardsofPlayers[i].Text = "Number Of Cards: "+ SelectedIO.GetHandCardsPlayer(i);
			}
		}

		private void lblNumOfCardsPlayerOne_Click(object sender, EventArgs e)
		{

		}

		public void AddToGBox(String p_card)
		{
			
			gBoxCardsOfCurrentPlayer.Text += p_card + "\n";
			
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
	}
}
