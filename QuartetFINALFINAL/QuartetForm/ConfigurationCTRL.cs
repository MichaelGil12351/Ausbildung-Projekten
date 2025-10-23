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

namespace QuartetForm
{
	public partial class ConfigurationCTRL : UserControl, IIOProvider
	{
		public ClassicQuarttet CurrentQuartet { get; set; }
		public ConfigurationCTRL()
		{
			InitializeComponent();
			//cBoxSelectDeck.Items.Add(CurrentQuartet.m_autoDeck);
			//cBoxNumOfPlayer.Items.Add("2 Player");
			//cBoxNumOfPlayer.Items.Add("3 Player");
			//cBoxNumOfPlayer.Items.Add("4 Player");
			//cBoxNumOfPlayer.SelectedItem = cBoxNumOfPlayer.Items[0];
		}
		private void button1_Click(object sender, EventArgs e)
		{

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
			//c.PlayerCount = cBoxNumOfPlayer.SelectedIndex + 2;

		}
		public string InputPlayerCount()
		{
			throw new NotImplementedException();
		}

		public string InputPlayerName()
		{
			throw new NotImplementedException();
		}
	}
}

