namespace QuartetFormNew
{
	partial class ConfigurationCtrl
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
			this.cBoxSelectDeck = new System.Windows.Forms.ComboBox();
			this.label1 = new System.Windows.Forms.Label();
			this.label2 = new System.Windows.Forms.Label();
			this.cBoxNumOfPlayer = new System.Windows.Forms.ComboBox();
			this.lblPlayerOne = new System.Windows.Forms.Label();
			this.txtBoxPlayerOne = new System.Windows.Forms.TextBox();
			this.txtBoxPlayerTwo = new System.Windows.Forms.TextBox();
			this.lblPlayerTwo = new System.Windows.Forms.Label();
			this.txtBoxPlayerFour = new System.Windows.Forms.TextBox();
			this.lblPlayerFour = new System.Windows.Forms.Label();
			this.txtBoxPlayerThree = new System.Windows.Forms.TextBox();
			this.lblPlayerThree = new System.Windows.Forms.Label();
			this.btnQuit = new System.Windows.Forms.Button();
			this.btnReset = new System.Windows.Forms.Button();
			this.btnPlay = new System.Windows.Forms.Button();
			this.label3 = new System.Windows.Forms.Label();
			this.cBoxSelectVariant = new System.Windows.Forms.ComboBox();
			this.SuspendLayout();
			// 
			// cBoxSelectDeck
			// 
			this.cBoxSelectDeck.FormattingEnabled = true;
			this.cBoxSelectDeck.Location = new System.Drawing.Point(21, 221);
			this.cBoxSelectDeck.Name = "cBoxSelectDeck";
			this.cBoxSelectDeck.Size = new System.Drawing.Size(121, 21);
			this.cBoxSelectDeck.TabIndex = 0;
			// 
			// label1
			// 
			this.label1.AutoSize = true;
			this.label1.Location = new System.Drawing.Point(18, 194);
			this.label1.Name = "label1";
			this.label1.Size = new System.Drawing.Size(33, 13);
			this.label1.TabIndex = 1;
			this.label1.Text = "Deck";
			// 
			// label2
			// 
			this.label2.AutoSize = true;
			this.label2.Location = new System.Drawing.Point(277, 44);
			this.label2.Name = "label2";
			this.label2.Size = new System.Drawing.Size(63, 13);
			this.label2.TabIndex = 2;
			this.label2.Text = "playerName";
			// 
			// cBoxNumOfPlayer
			// 
			this.cBoxNumOfPlayer.FormattingEnabled = true;
			this.cBoxNumOfPlayer.Location = new System.Drawing.Point(269, 68);
			this.cBoxNumOfPlayer.Name = "cBoxNumOfPlayer";
			this.cBoxNumOfPlayer.Size = new System.Drawing.Size(121, 21);
			this.cBoxNumOfPlayer.TabIndex = 3;
			this.cBoxNumOfPlayer.SelectedIndexChanged += new System.EventHandler(this.selectPlayerCount);
			// 
			// lblPlayerOne
			// 
			this.lblPlayerOne.AutoSize = true;
			this.lblPlayerOne.Location = new System.Drawing.Point(199, 128);
			this.lblPlayerOne.Name = "lblPlayerOne";
			this.lblPlayerOne.Size = new System.Drawing.Size(81, 13);
			this.lblPlayerOne.TabIndex = 4;
			this.lblPlayerOne.Text = "Name Of Player";
			// 
			// txtBoxPlayerOne
			// 
			this.txtBoxPlayerOne.Location = new System.Drawing.Point(286, 125);
			this.txtBoxPlayerOne.Name = "txtBoxPlayerOne";
			this.txtBoxPlayerOne.Size = new System.Drawing.Size(125, 20);
			this.txtBoxPlayerOne.TabIndex = 5;
			// 
			// txtBoxPlayerTwo
			// 
			this.txtBoxPlayerTwo.Location = new System.Drawing.Point(286, 157);
			this.txtBoxPlayerTwo.Name = "txtBoxPlayerTwo";
			this.txtBoxPlayerTwo.Size = new System.Drawing.Size(125, 20);
			this.txtBoxPlayerTwo.TabIndex = 7;
			// 
			// lblPlayerTwo
			// 
			this.lblPlayerTwo.AutoSize = true;
			this.lblPlayerTwo.Location = new System.Drawing.Point(199, 160);
			this.lblPlayerTwo.Name = "lblPlayerTwo";
			this.lblPlayerTwo.Size = new System.Drawing.Size(81, 13);
			this.lblPlayerTwo.TabIndex = 6;
			this.lblPlayerTwo.Text = "Name Of Player";
			this.lblPlayerTwo.Click += new System.EventHandler(this.label4_Click);
			// 
			// txtBoxPlayerFour
			// 
			this.txtBoxPlayerFour.Location = new System.Drawing.Point(286, 226);
			this.txtBoxPlayerFour.Name = "txtBoxPlayerFour";
			this.txtBoxPlayerFour.Size = new System.Drawing.Size(125, 20);
			this.txtBoxPlayerFour.TabIndex = 11;
			// 
			// lblPlayerFour
			// 
			this.lblPlayerFour.AutoSize = true;
			this.lblPlayerFour.Location = new System.Drawing.Point(199, 229);
			this.lblPlayerFour.Name = "lblPlayerFour";
			this.lblPlayerFour.Size = new System.Drawing.Size(81, 13);
			this.lblPlayerFour.TabIndex = 10;
			this.lblPlayerFour.Text = "Name Of Player";
			// 
			// txtBoxPlayerThree
			// 
			this.txtBoxPlayerThree.Location = new System.Drawing.Point(286, 194);
			this.txtBoxPlayerThree.Name = "txtBoxPlayerThree";
			this.txtBoxPlayerThree.Size = new System.Drawing.Size(125, 20);
			this.txtBoxPlayerThree.TabIndex = 9;
			// 
			// lblPlayerThree
			// 
			this.lblPlayerThree.AutoSize = true;
			this.lblPlayerThree.Location = new System.Drawing.Point(199, 197);
			this.lblPlayerThree.Name = "lblPlayerThree";
			this.lblPlayerThree.Size = new System.Drawing.Size(81, 13);
			this.lblPlayerThree.TabIndex = 8;
			this.lblPlayerThree.Text = "Name Of Player";
			// 
			// btnQuit
			// 
			this.btnQuit.Location = new System.Drawing.Point(47, 334);
			this.btnQuit.Name = "btnQuit";
			this.btnQuit.Size = new System.Drawing.Size(75, 60);
			this.btnQuit.TabIndex = 12;
			this.btnQuit.Text = "QUIT";
			this.btnQuit.UseVisualStyleBackColor = true;
			// 
			// btnReset
			// 
			this.btnReset.Location = new System.Drawing.Point(179, 334);
			this.btnReset.Name = "btnReset";
			this.btnReset.Size = new System.Drawing.Size(75, 60);
			this.btnReset.TabIndex = 13;
			this.btnReset.Text = "RESET";
			this.btnReset.UseVisualStyleBackColor = true;
			// 
			// btnPlay
			// 
			this.btnPlay.Location = new System.Drawing.Point(315, 334);
			this.btnPlay.Name = "btnPlay";
			this.btnPlay.Size = new System.Drawing.Size(75, 60);
			this.btnPlay.TabIndex = 14;
			this.btnPlay.Text = "PLAY";
			this.btnPlay.UseVisualStyleBackColor = true;
			this.btnPlay.Click += new System.EventHandler(this.btnPlayQuartet);
			// 
			// label3
			// 
			this.label3.AutoSize = true;
			this.label3.Location = new System.Drawing.Point(18, 44);
			this.label3.Name = "label3";
			this.label3.Size = new System.Drawing.Size(73, 13);
			this.label3.TabIndex = 15;
			this.label3.Text = "Select Variant";
			// 
			// cBoxSelectVariant
			// 
			this.cBoxSelectVariant.FormattingEnabled = true;
			this.cBoxSelectVariant.Location = new System.Drawing.Point(21, 68);
			this.cBoxSelectVariant.Name = "cBoxSelectVariant";
			this.cBoxSelectVariant.Size = new System.Drawing.Size(121, 21);
			this.cBoxSelectVariant.TabIndex = 16;
			// 
			// ConfigurationCtrl
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.Controls.Add(this.cBoxSelectVariant);
			this.Controls.Add(this.label3);
			this.Controls.Add(this.btnPlay);
			this.Controls.Add(this.btnReset);
			this.Controls.Add(this.btnQuit);
			this.Controls.Add(this.txtBoxPlayerFour);
			this.Controls.Add(this.lblPlayerFour);
			this.Controls.Add(this.txtBoxPlayerThree);
			this.Controls.Add(this.lblPlayerThree);
			this.Controls.Add(this.txtBoxPlayerTwo);
			this.Controls.Add(this.lblPlayerTwo);
			this.Controls.Add(this.txtBoxPlayerOne);
			this.Controls.Add(this.lblPlayerOne);
			this.Controls.Add(this.cBoxNumOfPlayer);
			this.Controls.Add(this.label2);
			this.Controls.Add(this.label1);
			this.Controls.Add(this.cBoxSelectDeck);
			this.Name = "ConfigurationCtrl";
			this.Size = new System.Drawing.Size(439, 444);
			this.ResumeLayout(false);
			this.PerformLayout();

		}

		#endregion

		private System.Windows.Forms.ComboBox cBoxSelectDeck;
		private System.Windows.Forms.Label label1;
		private System.Windows.Forms.Label label2;
		private System.Windows.Forms.ComboBox cBoxNumOfPlayer;
		private System.Windows.Forms.Label lblPlayerOne;
		private System.Windows.Forms.TextBox txtBoxPlayerOne;
		private System.Windows.Forms.TextBox txtBoxPlayerTwo;
		private System.Windows.Forms.Label lblPlayerTwo;
		private System.Windows.Forms.TextBox txtBoxPlayerFour;
		private System.Windows.Forms.Label lblPlayerFour;
		private System.Windows.Forms.TextBox txtBoxPlayerThree;
		private System.Windows.Forms.Label lblPlayerThree;
		private System.Windows.Forms.Button btnQuit;
		private System.Windows.Forms.Button btnReset;
		private System.Windows.Forms.Button btnPlay;
		private System.Windows.Forms.Label label3;
		private System.Windows.Forms.ComboBox cBoxSelectVariant;
	}
}
