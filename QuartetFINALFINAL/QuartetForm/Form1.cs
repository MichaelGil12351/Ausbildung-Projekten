using QuartetBackend;
using System.Windows.Forms;

namespace QuartetForm
{
	public partial class Form1 : Form, IIOProvider 
	{
		
		public Form1()
		{
			InitializeComponent();
			InitQuartet();
			ShowUserControl(ucConfiguration1);
		}

		public ClassicQuarttet CurrentQuartet {get; set;}


		void InitQuartet()
		{
			CurrentQuartet = new ClassicQuarttet();
		}
		

		private void ShowUserControl(UserControl p_control)
		{
			// Ocultar todos los UserControls
			//ucCardDesignerClassic.Visible = false;
			ucConfiguration1.Visible = false;
			//ucHomeScreen1.Visible = false;
			//ucPlayerrClassic.Visible = false;
			//ucCardDesignerClassic.Visible = false;


			// Mostrar el UserControl especificado
			p_control.Visible = true;

			// Ajustar el tamaño del formulario al tamaño del UserControl
			this.ClientSize = new Size(p_control.Width, p_control.Height);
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