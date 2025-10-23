namespace QuarttetForm
{
	partial class ClassicGameCtrl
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
			this.gBoxCardsOfCurrentPlayer = new System.Windows.Forms.GroupBox();
			this.gBoxInfoGame = new System.Windows.Forms.GroupBox();
			this.btnOk = new System.Windows.Forms.Button();
			this.lblCurrentPlayer = new System.Windows.Forms.Label();
			this.label2 = new System.Windows.Forms.Label();
			this.label1 = new System.Windows.Forms.Label();
			this.txtIdentifier = new System.Windows.Forms.TextBox();
			this.cBoxNameOfPlayers = new System.Windows.Forms.ComboBox();
			this.gBoxPlyFour = new System.Windows.Forms.GroupBox();
			this.lblNumOfCardsPlayerFour = new System.Windows.Forms.Label();
			this.lblNamePlayerFour = new System.Windows.Forms.Label();
			this.gBoxPlyThree = new System.Windows.Forms.GroupBox();
			this.lblNumOfCardsPlayerThree = new System.Windows.Forms.Label();
			this.lblNamePlayerThree = new System.Windows.Forms.Label();
			this.gBoxPlyOne = new System.Windows.Forms.GroupBox();
			this.lblNumOfCardsPlayerOne = new System.Windows.Forms.Label();
			this.lblNamePlayerOne = new System.Windows.Forms.Label();
			this.gBoxPlyTwo = new System.Windows.Forms.GroupBox();
			this.lblNumOfCardsPlayerTwo = new System.Windows.Forms.Label();
			this.lblNamePlayerTwo = new System.Windows.Forms.Label();
			this.lblWelcomeText = new System.Windows.Forms.Label();
			this.gBoxInfoGame.SuspendLayout();
			this.gBoxPlyFour.SuspendLayout();
			this.gBoxPlyThree.SuspendLayout();
			this.gBoxPlyOne.SuspendLayout();
			this.gBoxPlyTwo.SuspendLayout();
			this.SuspendLayout();
			// 
			// gBoxCardsOfCurrentPlayer
			// 
			this.gBoxCardsOfCurrentPlayer.Location = new System.Drawing.Point(110, 44);
			this.gBoxCardsOfCurrentPlayer.Margin = new System.Windows.Forms.Padding(2);
			this.gBoxCardsOfCurrentPlayer.Name = "gBoxCardsOfCurrentPlayer";
			this.gBoxCardsOfCurrentPlayer.Padding = new System.Windows.Forms.Padding(2);
			this.gBoxCardsOfCurrentPlayer.Size = new System.Drawing.Size(551, 114);
			this.gBoxCardsOfCurrentPlayer.TabIndex = 7;
			this.gBoxCardsOfCurrentPlayer.TabStop = false;
			// 
			// gBoxInfoGame
			// 
			this.gBoxInfoGame.Controls.Add(this.btnOk);
			this.gBoxInfoGame.Controls.Add(this.lblCurrentPlayer);
			this.gBoxInfoGame.Controls.Add(this.label2);
			this.gBoxInfoGame.Controls.Add(this.label1);
			this.gBoxInfoGame.Controls.Add(this.txtIdentifier);
			this.gBoxInfoGame.Controls.Add(this.cBoxNameOfPlayers);
			this.gBoxInfoGame.Location = new System.Drawing.Point(133, 162);
			this.gBoxInfoGame.Margin = new System.Windows.Forms.Padding(2);
			this.gBoxInfoGame.Name = "gBoxInfoGame";
			this.gBoxInfoGame.Padding = new System.Windows.Forms.Padding(2);
			this.gBoxInfoGame.Size = new System.Drawing.Size(501, 193);
			this.gBoxInfoGame.TabIndex = 9;
			this.gBoxInfoGame.TabStop = false;
			// 
			// btnOk
			// 
			this.btnOk.Location = new System.Drawing.Point(411, 133);
			this.btnOk.Name = "btnOk";
			this.btnOk.Size = new System.Drawing.Size(49, 45);
			this.btnOk.TabIndex = 5;
			this.btnOk.Text = "OK";
			this.btnOk.UseVisualStyleBackColor = true;
			this.btnOk.Click += new System.EventHandler(this.btnOK_Click);
			// 
			// lblCurrentPlayer
			// 
			this.lblCurrentPlayer.AutoSize = true;
			this.lblCurrentPlayer.Location = new System.Drawing.Point(13, 34);
			this.lblCurrentPlayer.Margin = new System.Windows.Forms.Padding(2, 0, 2, 0);
			this.lblCurrentPlayer.Name = "lblCurrentPlayer";
			this.lblCurrentPlayer.Size = new System.Drawing.Size(0, 13);
			this.lblCurrentPlayer.TabIndex = 4;
			// 
			// label2
			// 
			this.label2.AutoSize = true;
			this.label2.Location = new System.Drawing.Point(297, 37);
			this.label2.Margin = new System.Windows.Forms.Padding(2, 0, 2, 0);
			this.label2.Name = "label2";
			this.label2.Size = new System.Drawing.Size(75, 13);
			this.label2.TabIndex = 3;
			this.label2.Text = "Enter the Card";
			// 
			// label1
			// 
			this.label1.AutoSize = true;
			this.label1.Location = new System.Drawing.Point(13, 119);
			this.label1.Margin = new System.Windows.Forms.Padding(2, 0, 2, 0);
			this.label1.Name = "label1";
			this.label1.Size = new System.Drawing.Size(169, 13);
			this.label1.TabIndex = 2;
			this.label1.Text = "Which Player do you want to ask?";
			// 
			// txtIdentifier
			// 
			this.txtIdentifier.Location = new System.Drawing.Point(384, 34);
			this.txtIdentifier.Margin = new System.Windows.Forms.Padding(2);
			this.txtIdentifier.Name = "txtIdentifier";
			this.txtIdentifier.Size = new System.Drawing.Size(76, 20);
			this.txtIdentifier.TabIndex = 1;
			// 
			// cBoxNameOfPlayers
			// 
			this.cBoxNameOfPlayers.FormattingEnabled = true;
			this.cBoxNameOfPlayers.Location = new System.Drawing.Point(15, 146);
			this.cBoxNameOfPlayers.Margin = new System.Windows.Forms.Padding(2);
			this.cBoxNameOfPlayers.Name = "cBoxNameOfPlayers";
			this.cBoxNameOfPlayers.Size = new System.Drawing.Size(92, 21);
			this.cBoxNameOfPlayers.TabIndex = 0;
			// 
			// gBoxPlyFour
			// 
			this.gBoxPlyFour.Controls.Add(this.lblNumOfCardsPlayerFour);
			this.gBoxPlyFour.Controls.Add(this.lblNamePlayerFour);
			this.gBoxPlyFour.Location = new System.Drawing.Point(593, 400);
			this.gBoxPlyFour.Name = "gBoxPlyFour";
			this.gBoxPlyFour.Size = new System.Drawing.Size(113, 213);
			this.gBoxPlyFour.TabIndex = 8;
			this.gBoxPlyFour.TabStop = false;
			// 
			// lblNumOfCardsPlayerFour
			// 
			this.lblNumOfCardsPlayerFour.AutoSize = true;
			this.lblNumOfCardsPlayerFour.Location = new System.Drawing.Point(6, 63);
			this.lblNumOfCardsPlayerFour.Name = "lblNumOfCardsPlayerFour";
			this.lblNumOfCardsPlayerFour.Size = new System.Drawing.Size(35, 13);
			this.lblNumOfCardsPlayerFour.TabIndex = 6;
			this.lblNumOfCardsPlayerFour.Text = "label7";
			// 
			// lblNamePlayerFour
			// 
			this.lblNamePlayerFour.AutoSize = true;
			this.lblNamePlayerFour.Location = new System.Drawing.Point(6, 17);
			this.lblNamePlayerFour.Name = "lblNamePlayerFour";
			this.lblNamePlayerFour.Size = new System.Drawing.Size(35, 13);
			this.lblNamePlayerFour.TabIndex = 5;
			this.lblNamePlayerFour.Text = "label8";
			// 
			// gBoxPlyThree
			// 
			this.gBoxPlyThree.Controls.Add(this.lblNumOfCardsPlayerThree);
			this.gBoxPlyThree.Controls.Add(this.lblNamePlayerThree);
			this.gBoxPlyThree.Location = new System.Drawing.Point(401, 400);
			this.gBoxPlyThree.Name = "gBoxPlyThree";
			this.gBoxPlyThree.Size = new System.Drawing.Size(113, 213);
			this.gBoxPlyThree.TabIndex = 5;
			this.gBoxPlyThree.TabStop = false;
			// 
			// lblNumOfCardsPlayerThree
			// 
			this.lblNumOfCardsPlayerThree.AutoSize = true;
			this.lblNumOfCardsPlayerThree.Location = new System.Drawing.Point(6, 63);
			this.lblNumOfCardsPlayerThree.Name = "lblNumOfCardsPlayerThree";
			this.lblNumOfCardsPlayerThree.Size = new System.Drawing.Size(35, 13);
			this.lblNumOfCardsPlayerThree.TabIndex = 6;
			this.lblNumOfCardsPlayerThree.Text = "label5";
			// 
			// lblNamePlayerThree
			// 
			this.lblNamePlayerThree.AutoSize = true;
			this.lblNamePlayerThree.Location = new System.Drawing.Point(6, 17);
			this.lblNamePlayerThree.Name = "lblNamePlayerThree";
			this.lblNamePlayerThree.Size = new System.Drawing.Size(35, 13);
			this.lblNamePlayerThree.TabIndex = 5;
			this.lblNamePlayerThree.Text = "label6";
			// 
			// gBoxPlyOne
			// 
			this.gBoxPlyOne.Controls.Add(this.lblNumOfCardsPlayerOne);
			this.gBoxPlyOne.Controls.Add(this.lblNamePlayerOne);
			this.gBoxPlyOne.Location = new System.Drawing.Point(28, 400);
			this.gBoxPlyOne.Name = "gBoxPlyOne";
			this.gBoxPlyOne.Size = new System.Drawing.Size(113, 213);
			this.gBoxPlyOne.TabIndex = 6;
			this.gBoxPlyOne.TabStop = false;
			// 
			// lblNumOfCardsPlayerOne
			// 
			this.lblNumOfCardsPlayerOne.AutoSize = true;
			this.lblNumOfCardsPlayerOne.Location = new System.Drawing.Point(6, 63);
			this.lblNumOfCardsPlayerOne.Name = "lblNumOfCardsPlayerOne";
			this.lblNumOfCardsPlayerOne.Size = new System.Drawing.Size(35, 13);
			this.lblNumOfCardsPlayerOne.TabIndex = 1;
			this.lblNumOfCardsPlayerOne.Text = "label2";
			// 
			// lblNamePlayerOne
			// 
			this.lblNamePlayerOne.AutoSize = true;
			this.lblNamePlayerOne.Location = new System.Drawing.Point(6, 16);
			this.lblNamePlayerOne.Name = "lblNamePlayerOne";
			this.lblNamePlayerOne.Size = new System.Drawing.Size(35, 13);
			this.lblNamePlayerOne.TabIndex = 0;
			this.lblNamePlayerOne.Text = "label1";
			// 
			// gBoxPlyTwo
			// 
			this.gBoxPlyTwo.Controls.Add(this.lblNumOfCardsPlayerTwo);
			this.gBoxPlyTwo.Controls.Add(this.lblNamePlayerTwo);
			this.gBoxPlyTwo.Location = new System.Drawing.Point(208, 400);
			this.gBoxPlyTwo.Name = "gBoxPlyTwo";
			this.gBoxPlyTwo.Size = new System.Drawing.Size(113, 213);
			this.gBoxPlyTwo.TabIndex = 4;
			this.gBoxPlyTwo.TabStop = false;
			// 
			// lblNumOfCardsPlayerTwo
			// 
			this.lblNumOfCardsPlayerTwo.AutoSize = true;
			this.lblNumOfCardsPlayerTwo.Location = new System.Drawing.Point(6, 63);
			this.lblNumOfCardsPlayerTwo.Name = "lblNumOfCardsPlayerTwo";
			this.lblNumOfCardsPlayerTwo.Size = new System.Drawing.Size(35, 13);
			this.lblNumOfCardsPlayerTwo.TabIndex = 4;
			this.lblNumOfCardsPlayerTwo.Text = "label3";
			// 
			// lblNamePlayerTwo
			// 
			this.lblNamePlayerTwo.AutoSize = true;
			this.lblNamePlayerTwo.Location = new System.Drawing.Point(6, 22);
			this.lblNamePlayerTwo.Name = "lblNamePlayerTwo";
			this.lblNamePlayerTwo.Size = new System.Drawing.Size(35, 13);
			this.lblNamePlayerTwo.TabIndex = 3;
			this.lblNamePlayerTwo.Text = "label4";
			// 
			// lblWelcomeText
			// 
			this.lblWelcomeText.Location = new System.Drawing.Point(230, 19);
			this.lblWelcomeText.Name = "lblWelcomeText";
			this.lblWelcomeText.Size = new System.Drawing.Size(348, 13);
			this.lblWelcomeText.TabIndex = 10;
			this.lblWelcomeText.Text = "0";
			// 
			// ClassicGameCtrl
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.Controls.Add(this.lblWelcomeText);
			this.Controls.Add(this.gBoxCardsOfCurrentPlayer);
			this.Controls.Add(this.gBoxInfoGame);
			this.Controls.Add(this.gBoxPlyFour);
			this.Controls.Add(this.gBoxPlyThree);
			this.Controls.Add(this.gBoxPlyOne);
			this.Controls.Add(this.gBoxPlyTwo);
			this.Name = "ClassicGameCtrl";
			this.Size = new System.Drawing.Size(735, 656);
			this.Load += new System.EventHandler(this.ClassicGameCtrl_Load);
			this.gBoxInfoGame.ResumeLayout(false);
			this.gBoxInfoGame.PerformLayout();
			this.gBoxPlyFour.ResumeLayout(false);
			this.gBoxPlyFour.PerformLayout();
			this.gBoxPlyThree.ResumeLayout(false);
			this.gBoxPlyThree.PerformLayout();
			this.gBoxPlyOne.ResumeLayout(false);
			this.gBoxPlyOne.PerformLayout();
			this.gBoxPlyTwo.ResumeLayout(false);
			this.gBoxPlyTwo.PerformLayout();
			this.ResumeLayout(false);

		}

		#endregion

		private System.Windows.Forms.GroupBox gBoxCardsOfCurrentPlayer;
		private System.Windows.Forms.GroupBox gBoxInfoGame;
		private System.Windows.Forms.Button btnOk;
		private System.Windows.Forms.Label lblCurrentPlayer;
		private System.Windows.Forms.Label label2;
		private System.Windows.Forms.Label label1;
		private System.Windows.Forms.TextBox txtIdentifier;
		private System.Windows.Forms.ComboBox cBoxNameOfPlayers;
		private System.Windows.Forms.GroupBox gBoxPlyFour;
		private System.Windows.Forms.Label lblNumOfCardsPlayerFour;
		private System.Windows.Forms.Label lblNamePlayerFour;
		private System.Windows.Forms.GroupBox gBoxPlyThree;
		private System.Windows.Forms.Label lblNumOfCardsPlayerThree;
		private System.Windows.Forms.Label lblNamePlayerThree;
		private System.Windows.Forms.GroupBox gBoxPlyOne;
		private System.Windows.Forms.Label lblNumOfCardsPlayerOne;
		private System.Windows.Forms.Label lblNamePlayerOne;
		private System.Windows.Forms.GroupBox gBoxPlyTwo;
		private System.Windows.Forms.Label lblNumOfCardsPlayerTwo;
		private System.Windows.Forms.Label lblNamePlayerTwo;
		private System.Windows.Forms.Label lblWelcomeText;
	}
}
