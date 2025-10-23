namespace QuartetForm
{
	partial class UCConfigurationx
	{
		/// <summary> 
		/// Required designer variable.
		/// </summary>
		private System.ComponentModel.IContainer components = null;

		/// <summary> 
		/// Clean up any resources being used.
		/// </summary>
		/// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
		protected override void Dispose(bool disposing)
		{
			if (disposing && (components != null))
			{
				components.Dispose();
			}
			base.Dispose(disposing);
		}

		#region Component Designer generated code

		/// <summary> 
		/// Required method for Designer support - do not modify 
		/// the contents of this method with the code editor.
		/// </summary>
		private void InitializeComponent()
		{
			this.label1 = new System.Windows.Forms.Label();
			this.label2 = new System.Windows.Forms.Label();
			this.label3 = new System.Windows.Forms.Label();
			this.cBoxSelectVariant = new System.Windows.Forms.ComboBox();
			this.cBoxSelectDeck = new System.Windows.Forms.ComboBox();
			this.cBoxNumOfPlayer = new System.Windows.Forms.ComboBox();
			this.lblPlayerOne = new System.Windows.Forms.Label();
			this.lblPlayerTwo = new System.Windows.Forms.Label();
			this.lblPlayerThree = new System.Windows.Forms.Label();
			this.lblPlayerFour = new System.Windows.Forms.Label();
			this.txtBoxPlayerOne = new System.Windows.Forms.TextBox();
			this.txtBoxPlayerTwo = new System.Windows.Forms.TextBox();
			this.txtBoxPlayerThree = new System.Windows.Forms.TextBox();
			this.txtBoxPlayerFour = new System.Windows.Forms.TextBox();
			this.button1 = new System.Windows.Forms.Button();
			this.button3 = new System.Windows.Forms.Button();
			this.button4 = new System.Windows.Forms.Button();
			this.SuspendLayout();
			// 
			// label1
			// 
			this.label1.AutoSize = true;
			this.label1.Location = new System.Drawing.Point(20, 54);
			this.label1.Name = "label1";
			this.label1.Size = new System.Drawing.Size(77, 15);
			this.label1.TabIndex = 0;
			this.label1.Text = "Select Variant";
			// 
			// label2
			// 
			this.label2.AutoSize = true;
			this.label2.Location = new System.Drawing.Point(239, 54);
			this.label2.Name = "label2";
			this.label2.Size = new System.Drawing.Size(102, 15);
			this.label2.TabIndex = 1;
			this.label2.Text = "Number Of Player";
			// 
			// label3
			// 
			this.label3.AutoSize = true;
			this.label3.Location = new System.Drawing.Point(30, 239);
			this.label3.Name = "label3";
			this.label3.Size = new System.Drawing.Size(67, 15);
			this.label3.TabIndex = 2;
			this.label3.Text = "Select Deck";
			// 
			// cBoxSelectVariant
			// 
			this.cBoxSelectVariant.FormattingEnabled = true;
			this.cBoxSelectVariant.Location = new System.Drawing.Point(20, 92);
			this.cBoxSelectVariant.Name = "cBoxSelectVariant";
			this.cBoxSelectVariant.Size = new System.Drawing.Size(121, 23);
			this.cBoxSelectVariant.TabIndex = 3;
			// 
			// cBoxSelectDeck
			// 
			this.cBoxSelectDeck.FormattingEnabled = true;
			this.cBoxSelectDeck.Location = new System.Drawing.Point(20, 280);
			this.cBoxSelectDeck.Name = "cBoxSelectDeck";
			this.cBoxSelectDeck.Size = new System.Drawing.Size(121, 23);
			this.cBoxSelectDeck.TabIndex = 4;
			// 
			// cBoxNumOfPlayer
			// 
			this.cBoxNumOfPlayer.FormattingEnabled = true;
			this.cBoxNumOfPlayer.Location = new System.Drawing.Point(239, 92);
			this.cBoxNumOfPlayer.Name = "cBoxNumOfPlayer";
			this.cBoxNumOfPlayer.Size = new System.Drawing.Size(121, 23);
			this.cBoxNumOfPlayer.TabIndex = 5;
			this.cBoxNumOfPlayer.SelectedIndexChanged += new System.EventHandler(this.selectPlayerCount);
			// 
			// lblPlayerOne
			// 
			this.lblPlayerOne.AutoSize = true;
			this.lblPlayerOne.Location = new System.Drawing.Point(212, 197);
			this.lblPlayerOne.Name = "lblPlayerOne";
			this.lblPlayerOne.Size = new System.Drawing.Size(90, 15);
			this.lblPlayerOne.TabIndex = 6;
			this.lblPlayerOne.Text = "Name Of Player";
			// 
			// lblPlayerTwo
			// 
			this.lblPlayerTwo.AutoSize = true;
			this.lblPlayerTwo.Location = new System.Drawing.Point(212, 227);
			this.lblPlayerTwo.Name = "lblPlayerTwo";
			this.lblPlayerTwo.Size = new System.Drawing.Size(90, 15);
			this.lblPlayerTwo.TabIndex = 7;
			this.lblPlayerTwo.Text = "Name Of Player";
			// 
			// lblPlayerThree
			// 
			this.lblPlayerThree.AutoSize = true;
			this.lblPlayerThree.Location = new System.Drawing.Point(212, 258);
			this.lblPlayerThree.Name = "lblPlayerThree";
			this.lblPlayerThree.Size = new System.Drawing.Size(90, 15);
			this.lblPlayerThree.TabIndex = 8;
			this.lblPlayerThree.Text = "Name Of Player";
			// 
			// lblPlayerFour
			// 
			this.lblPlayerFour.AutoSize = true;
			this.lblPlayerFour.Location = new System.Drawing.Point(212, 290);
			this.lblPlayerFour.Name = "lblPlayerFour";
			this.lblPlayerFour.Size = new System.Drawing.Size(90, 15);
			this.lblPlayerFour.TabIndex = 9;
			this.lblPlayerFour.Text = "Name Of Player";
			// 
			// txtBoxPlayerOne
			// 
			this.txtBoxPlayerOne.Location = new System.Drawing.Point(310, 193);
			this.txtBoxPlayerOne.Name = "txtBoxPlayerOne";
			this.txtBoxPlayerOne.Size = new System.Drawing.Size(100, 23);
			this.txtBoxPlayerOne.TabIndex = 10;
			// 
			// txtBoxPlayerTwo
			// 
			this.txtBoxPlayerTwo.Location = new System.Drawing.Point(310, 226);
			this.txtBoxPlayerTwo.Name = "txtBoxPlayerTwo";
			this.txtBoxPlayerTwo.Size = new System.Drawing.Size(100, 23);
			this.txtBoxPlayerTwo.TabIndex = 11;
			// 
			// txtBoxPlayerThree
			// 
			this.txtBoxPlayerThree.Location = new System.Drawing.Point(310, 255);
			this.txtBoxPlayerThree.Name = "txtBoxPlayerThree";
			this.txtBoxPlayerThree.Size = new System.Drawing.Size(100, 23);
			this.txtBoxPlayerThree.TabIndex = 12;
			// 
			// txtBoxPlayerFour
			// 
			this.txtBoxPlayerFour.Location = new System.Drawing.Point(310, 287);
			this.txtBoxPlayerFour.Name = "txtBoxPlayerFour";
			this.txtBoxPlayerFour.Size = new System.Drawing.Size(100, 23);
			this.txtBoxPlayerFour.TabIndex = 13;
			// 
			// button1
			// 
			this.button1.Location = new System.Drawing.Point(45, 346);
			this.button1.Name = "button1";
			this.button1.Size = new System.Drawing.Size(52, 46);
			this.button1.TabIndex = 14;
			this.button1.Text = "QUIT";
			this.button1.UseVisualStyleBackColor = true;
			this.button1.Click += new System.EventHandler(this.button1_Click);
			// 
			// button3
			// 
			this.button3.Location = new System.Drawing.Point(185, 346);
			this.button3.Name = "button3";
			this.button3.Size = new System.Drawing.Size(52, 46);
			this.button3.TabIndex = 16;
			this.button3.Text = "RESET";
			this.button3.UseVisualStyleBackColor = true;
			// 
			// button4
			// 
			this.button4.Location = new System.Drawing.Point(321, 346);
			this.button4.Name = "button4";
			this.button4.Size = new System.Drawing.Size(52, 46);
			this.button4.TabIndex = 17;
			this.button4.Text = "PLAY";
			this.button4.UseVisualStyleBackColor = true;
			// 
			// UCConfigurationx
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.Controls.Add(this.button4);
			this.Controls.Add(this.button3);
			this.Controls.Add(this.button1);
			this.Controls.Add(this.txtBoxPlayerFour);
			this.Controls.Add(this.txtBoxPlayerThree);
			this.Controls.Add(this.txtBoxPlayerTwo);
			this.Controls.Add(this.txtBoxPlayerOne);
			this.Controls.Add(this.lblPlayerFour);
			this.Controls.Add(this.lblPlayerThree);
			this.Controls.Add(this.lblPlayerTwo);
			this.Controls.Add(this.lblPlayerOne);
			this.Controls.Add(this.cBoxNumOfPlayer);
			this.Controls.Add(this.cBoxSelectDeck);
			this.Controls.Add(this.cBoxSelectVariant);
			this.Controls.Add(this.label3);
			this.Controls.Add(this.label2);
			this.Controls.Add(this.label1);
			this.Name = "UCConfigurationx";
			this.Size = new System.Drawing.Size(445, 428);
			this.ResumeLayout(false);
			this.PerformLayout();

		}

		#endregion

		private Label label1;
		private Label label2;
		private Label label3;
		private ComboBox cBoxSelectVariant;
		private ComboBox cBoxSelectDeck;
		private ComboBox cBoxNumOfPlayer;
		private Label lblPlayerOne;
		private Label lblPlayerTwo;
		private Label lblPlayerThree;
		private Label lblPlayerFour;
		private TextBox txtBoxPlayerOne;
		private TextBox txtBoxPlayerTwo;
		private TextBox txtBoxPlayerThree;
		private TextBox txtBoxPlayerFour;
		private Button button1;
		private Button button3;
		private Button button4;
	}
}
