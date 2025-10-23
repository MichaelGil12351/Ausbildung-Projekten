using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Taschenrechner
{
	public partial class Form1 : Form
	{
		char m_operators;
		string input = string.Empty;
		string m_firstNumber = string.Empty;
		string m_secondNumber = string.Empty;
		string m_secondNumberMemory = string.Empty;
		double m_result = 0;
		public Form1()
		{
			InitializeComponent();
			InitiliazeButtons();

			this.KeyPreview = true;
			this.KeyDown += new KeyEventHandler(Form1_KeyDown);
			foreach (Control control in this.Controls)
			{
				if (control is Button)
				{
					control.PreviewKeyDown += new PreviewKeyDownEventHandler(Button_PreviewKeyDown);
				}
			}
		}
		private void Form1_KeyDown(object sender, KeyEventArgs e)
	{
			switch (e.KeyCode)
			{
				case Keys.D0:
				case Keys.NumPad0:
					button0.PerformClick();
					e.Handled = true;
					break;
				case Keys.D1:
				case Keys.NumPad1:
					button1.PerformClick();
					e.Handled = true;
					break;
				case Keys.D2:
				case Keys.NumPad2:
					button2.PerformClick();
					e.Handled = true;
					break;
				case Keys.D3:
				case Keys.NumPad3:
					button3.PerformClick();
					e.Handled = true;
					break;
				case Keys.D4:
				case Keys.NumPad4:
					button4.PerformClick();
					e.Handled = true;
					break;
				case Keys.D5:
				case Keys.NumPad5:
					button5.PerformClick();
					e.Handled = true;
					break;
				case Keys.D6:
				case Keys.NumPad6:
					button6.PerformClick();
					e.Handled = true;
					break;
				case Keys.D7:
				case Keys.NumPad7:
					button7.PerformClick();
					e.Handled = true;
					break;
				case Keys.D8:
				case Keys.NumPad8:
					button8.PerformClick();
					e.Handled = true;
					break;
				case Keys.D9:
				case Keys.NumPad9:
					button9.PerformClick();
					e.Handled = true;
					break;

				case Keys.Add:
					buttonAdd.PerformClick();
					e.Handled = true;
					break;
				case Keys.Subtract:
					buttonSubtract.PerformClick();
					e.Handled = true;
					break;
				case Keys.Multiply:
					buttonMultiply.PerformClick();
					e.Handled = true;
					break;
				case Keys.Divide:
					buttonDivision.PerformClick();
					e.Handled = true;
					break;
				case Keys.Enter:
					buttonEquals.PerformClick();
					e.Handled = true;
					break;
				case Keys.Back:
					buttonDeleteCharacter.PerformClick();
					e.Handled = true;
					break;
				case Keys.Decimal:
					buttonKomma.PerformClick();
					e.Handled = true;
					break;
				case Keys.C:
					buttonCleanSecondNumber.PerformClick();
					e.Handled = true;
					break;
				case Keys.X:
					buttonCleanAll.PerformClick();
					e.Handled = true;
					break;
			}
		}


		private void InitiliazeButtons()
		{
			//Zahlen 
			button0.Tag = 0;		
			button1.Tag = 1;
			button2.Tag = 2;
			button3.Tag = 3;
			button4.Tag = 4;
			button5.Tag = 5;
			button6.Tag = 6;
			button7.Tag = 7;
			button8.Tag = 8;
			button9.Tag = 9;

			// Methode ButtonNumber_Click für die Zahlen hinzufügen
			button0.Click += ButtonNumber_Click;
			
			button1.Click += ButtonNumber_Click;
			button2.Click += ButtonNumber_Click;
			button3.Click += ButtonNumber_Click;
			button4.Click += ButtonNumber_Click;
			button5.Click += ButtonNumber_Click;
			button6.Click += ButtonNumber_Click;
			button7.Click += ButtonNumber_Click;
			button8.Click += ButtonNumber_Click;
			button9.Click += ButtonNumber_Click;

			//Operator
			buttonAdd.Tag = '+';
			buttonSubtract.Tag = '-';
			buttonDivision.Tag = '/';
			buttonMultiply.Tag = '*';

			//Methode ButtonOperator_Click für die Operatoren hinzufügen
			buttonAdd.Click += ButtonOperator_Click;
			buttonSubtract.Click += ButtonOperator_Click;
			buttonDivision.Click += ButtonOperator_Click;
			buttonMultiply.Click += ButtonOperator_Click;

			//Extras
			buttonEquals.Click += ButtonEquals_Click;
			buttonDeleteCharacter.Click += ButtonDeleteCharacter_Click;
			buttonCleanAll.Click += ButtonCleanAll_Click;
			buttonChangeSimbol.Click += ButtonChangeSimbol_Click;
			buttonKomma.Click += ButtonKomma_Click;
			buttonCleanSecondNumber.Click += buttonCleanSecondNumber_Click;

			this.Controls.Add(this.button0);
		}

		private void ButtonOperator_Click(object sender, EventArgs e)
		{
			Button button2 = (Button)sender;
			char newOperation = (char)button2.Tag;

			if (!string.IsNullOrEmpty(input))   // Prüft, ob die Eingabe Null ist
			{
				if (!string.IsNullOrEmpty(m_firstNumber) && !string.IsNullOrEmpty(m_secondNumber))  // Prüft, ob die erste Zahl leer ist
				{
					textBoxPrint2.Text = "";
					m_firstNumber = textBoxPrint.Text; // Die letzte Zahl ist jetzt die FirstNumber			
					
				}
				else
				{
					m_firstNumber = input; 
				}

				m_operators = newOperation; // Neue Operator wird eingesetzt
				textBoxPrint2.Text = m_firstNumber;
				textBoxPrint2.Text += " " + m_operators;
				input = string.Empty; // Eingabe leer machen			
			}
			else
			{
				m_firstNumber = textBoxPrint.Text;
				textBoxPrint2.Text = string.Empty;
				m_operators = newOperation; // Neuen operator auswählen	
				textBoxPrint2.Text += m_firstNumber;
				textBoxPrint2.Text += " " + m_operators;
			}
			
		}
		private void Button_PreviewKeyDown(object sender, PreviewKeyDownEventArgs e)
		{
			if (e.KeyCode == Keys.Enter)
			{
				e.IsInputKey = true;
			}
		}

		private void ButtonNumber_Click(object sender, EventArgs e)
		{
			Button button = (Button)sender;
			int number = (int)button.Tag;
			input += number.ToString();
			textBoxPrint.Text = input;
		}

		private void ButtonEquals_Click(object sender, EventArgs e)
		{
			if (string.IsNullOrWhiteSpace(m_firstNumber))
			{
				textBoxPrint2.Text = string.Empty;
				double newResult;
				newResult = m_result;
				double n2 = double.Parse(m_secondNumberMemory);
				input = newResult.ToString();
				switch (m_operators)
				{
					case '+':
						m_result = newResult + n2;
						break;
					case '-':
						m_result = newResult - n2;
						break;
					case '/':
						if (n2 != 0)
							m_result = newResult / n2;
						else
						{
							MessageBox.Show("Cant divide by 0");
						}

						break;
					case '*':
						m_result = newResult * n2;
						break;
				}
				textBoxPrint2.Text += input;
				textBoxPrint2.Text += " " + m_operators;
				textBoxPrint2.Text += " " + m_secondNumberMemory;
				textBoxPrint2.Text += " =";
				textBoxPrint.Text = m_result.ToString();
				m_firstNumber = m_result.ToString();
				
			}
			
			else
			{
				double n1;
				double n2;
				m_secondNumber = input;
				m_secondNumberMemory = input;
				textBoxPrint2.Text += " " + m_secondNumber;
				n1 = double.Parse(m_firstNumber.ToString());
				n2 = double.Parse(m_secondNumber.ToString());

				switch (m_operators)
				{
					case '+':
						m_result = n1 + n2;
						break;
					case '-':
						m_result = n1 - n2;
						break;
					case '/':
						if (n2 != 0)
							m_result = n1 / n2;
						else
						{
							MessageBox.Show("Cant divide by 0");
						}

						break;
					case '*':
						m_result = n1 * n2;
						break;
				}

				textBoxPrint2.Text += " =";
				textBoxPrint.Text = m_result.ToString();
			}

			input = string.Empty;
			m_firstNumber = string.Empty; // Reset operand 1
			m_secondNumber = string.Empty;
		}

		private void ButtonDeleteCharacter_Click(object sender, EventArgs e)
		{
			if(input.Length>0)
			{
				input =	input.Substring(0 , input.Length -1 );
				textBoxPrint.Text= input;
			}
		}

		private void ButtonCleanAll_Click(object sender, EventArgs e)
		{
			input = string.Empty;
			m_firstNumber = string.Empty;
			m_secondNumber = string.Empty;
			textBoxPrint.Text = input;
			textBoxPrint2.Text = input;
		}
		private void ButtonChangeSimbol_Click(object sender, EventArgs e)
		{
			double value;
			//!string.IsNullOrEmpty(input) &&
			if (double.TryParse(input, out value))
			{
				m_result = -m_result;
				value = -value;
				input = value.ToString();
				textBoxPrint.Text = input;
			}
		}
		private void ButtonKomma_Click(object sender, EventArgs e)
		{
			string coma = ",";
			if (!input.Contains(coma))
			{
				textBoxPrint.Text += coma;
				input += coma;
			}
			
		}
		private void buttonCleanSecondNumber_Click(object sender, EventArgs e)
		{
			input = string.Empty;
			textBoxPrint.Text = string.Empty;
		}

		private void button6_Click(object sender, EventArgs e)
		{
			
		}	
	}
}
