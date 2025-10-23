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

namespace QuartetFormNew
{
	public partial class ConfigurationCtrl : UserControl 
	{	
		public int m_playerCount;

		public IIOProvider SelectedIO { get; set; }

		public ConfigurationCtrl()
		{
			InitializeComponent();
			cBoxNumOfPlayer.Items.Add("2 Player");
			cBoxNumOfPlayer.Items.Add("3 Player");
			cBoxNumOfPlayer.Items.Add("4 Player");
			cBoxSelectDeck.Items.Add(DeckChoice.Auto);
			cBoxSelectDeck.Items.Add(DeckChoice.Hero);
			cBoxSelectVariant.Items.Add(Variant.Classic);
			cBoxSelectVariant.Items.Add(Variant.Trumpf);
			cBoxNumOfPlayer.SelectedItem = cBoxNumOfPlayer.Items[0];
		}

		
		private void selectPlayerCount(object sender, EventArgs e)
		{
			switch (cBoxNumOfPlayer.SelectedIndex)
			{
				case 0:
					lblPlayerThree.Visible = false;
					txtBoxPlayerThree.Visible = false;
					lblPlayerFour.Visible = false;
					txtBoxPlayerFour.Visible = false;
					break;
				case 1:
					lblPlayerThree.Visible = true;
					txtBoxPlayerThree.Visible = true;
					lblPlayerFour.Visible = false;
					txtBoxPlayerFour.Visible = false;
					break;
				case 2:
					lblPlayerThree.Visible = true;
					txtBoxPlayerThree.Visible = true;
					lblPlayerFour.Visible = true;
					txtBoxPlayerFour.Visible = true;
					break;
			}
			m_playerCount = cBoxNumOfPlayer.SelectedIndex + 2;
		}

		private void label4_Click(object sender, EventArgs e)
		{

		}

		private void btnPlayQuartet(object sender, EventArgs e)
		{
			//SelectedIO.SetGameVariant(GameCases.PlayScreenQuarttet);
		}
		public List<String> GetNameOfPlayer()
		{
			return new List<String> { txtBoxPlayerOne.Text, txtBoxPlayerTwo.Text , txtBoxPlayerThree.Text, txtBoxPlayerFour.Text};
		}

		public Variant GetVariant()
		{
			return (Variant)cBoxSelectDeck.SelectedItem;
		}

		public DeckChoice GetDeck()
		{
			return (DeckChoice)cBoxSelectDeck.SelectedItem;
		}
		public int GetNumberOfPlayer()
		{
			return m_playerCount;
		}

		public void SetGameVariant(GameCases p_state)
		{
			throw new NotImplementedException();
		}
	}

}
