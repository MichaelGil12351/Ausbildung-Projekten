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
using static System.Windows.Forms.VisualStyles.VisualStyleElement;

namespace QuarttetForm
{
	public partial class ConfigurationCtrl : UserControl, IUserControl
	{
		public IIOProvider SelectedIO { get; set; }
		public ConfigurationCtrl()
		{
			InitializeComponent();
			cBoxNumOfPlayer.Items.Add("2 Player");
			cBoxNumOfPlayer.Items.Add("3 Player");
			cBoxNumOfPlayer.Items.Add("4 Player");
			cBoxSelectDeck.Items.Add(ConfigurationChoice.DeckChoice.Auto);
			cBoxSelectDeck.Items.Add(ConfigurationChoice.DeckChoice.Hero);
			cBoxSelectVariant.Items.Add(ConfigurationChoice.Variant.Classic);
			cBoxSelectVariant.Items.Add(ConfigurationChoice.Variant.Trumpf);
			cBoxNumOfPlayer.SelectedItem = cBoxNumOfPlayer.Items[0];
		}
		public int m_playerCount;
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
		public List<String> GetNameOfPlayer()
		{
			return new List<String> { txtBoxPlayerOne.Text, txtBoxPlayerTwo.Text, txtBoxPlayerThree.Text, txtBoxPlayerFour.Text };
		}
		public ConfigurationChoice.Variant GetVariant()
		{
			var selectedItem = cBoxSelectVariant.SelectedItem;
			if (cBoxSelectVariant.SelectedItem != null)
			{
				// Greife sicher auf SelectedItem zu
				selectedItem = cBoxSelectVariant.SelectedItem;
				// Weiterverarbeitung mit selectedItem
			}
			else
			{
				MessageBox.Show("Bitte wählen Sie ein Element aus der Liste aus.");
			}
			return (ConfigurationChoice.Variant)selectedItem;
		}

		public ConfigurationChoice.DeckChoice GetDeck()
		{
			var selectedItem = cBoxSelectVariant.SelectedItem;
			if (cBoxSelectDeck.SelectedItem != null)
			{
				// Greife sicher auf SelectedItem zu
				selectedItem = cBoxSelectVariant.SelectedItem;
				// Weiterverarbeitung mit selectedItem
			}
			else
			{
				MessageBox.Show("Bitte wählen Sie ein Element aus der Liste aus.");

			}
			return (ConfigurationChoice.DeckChoice)selectedItem;
		}
		public int GetNumberOfPlayer()
		{
			return m_playerCount;
		}
		private void btnPlayQuartet(object sender, EventArgs e)
		{
			SelectedIO.SetGameState(GameCases.Play);
		}
	}
}
