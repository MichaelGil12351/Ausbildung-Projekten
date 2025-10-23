namespace QuartetFormNew
{
	partial class Form1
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

		#region Windows Form Designer generated code

		/// <summary>
		/// Required method for Designer support - do not modify
		/// the contents of this method with the code editor.
		/// </summary>
		private void InitializeComponent()
		{
			this.gameClassicCtrl1 = new QuartetFormNew.GameClassicCtrl();
			this.configurationCtrl1 = new QuartetFormNew.ConfigurationCtrl();
			this.SuspendLayout();
			// 
			// gameClassicCtrl1
			// 
			this.gameClassicCtrl1.Location = new System.Drawing.Point(0, 3);
			this.gameClassicCtrl1.Name = "gameClassicCtrl1";
			this.gameClassicCtrl1.SelectedIO = null;
			this.gameClassicCtrl1.Size = new System.Drawing.Size(735, 656);
			this.gameClassicCtrl1.TabIndex = 1;
			// 
			// configurationCtrl1
			// 
			this.configurationCtrl1.Location = new System.Drawing.Point(0, 3);
			this.configurationCtrl1.Name = "configurationCtrl1";
			this.configurationCtrl1.SelectedIO = null;
			this.configurationCtrl1.Size = new System.Drawing.Size(442, 444);
			this.configurationCtrl1.TabIndex = 0;
			// 
			// Form1
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.ClientSize = new System.Drawing.Size(445, 450);
			this.Controls.Add(this.gameClassicCtrl1);
			this.Controls.Add(this.configurationCtrl1);
			this.Name = "Form1";
			this.Text = "Form1";
			this.ResumeLayout(false);

		}

		#endregion

		private ConfigurationCtrl configurationCtrl1;
		private GameClassicCtrl gameClassicCtrl1;
	}
}

