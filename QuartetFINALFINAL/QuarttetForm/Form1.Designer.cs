namespace QuarttetForm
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
			this.configurationCtrl = new QuarttetForm.ConfigurationCtrl();
			this.classicGameCtrl = new QuarttetForm.ClassicGameCtrl();
			this.SuspendLayout();
			// 
			// configurationCtrl
			// 
			this.configurationCtrl.Location = new System.Drawing.Point(1, 3);
			this.configurationCtrl.Name = "configurationCtrl";
			this.configurationCtrl.SelectedIO = null;
			this.configurationCtrl.Size = new System.Drawing.Size(439, 444);
			this.configurationCtrl.TabIndex = 0;
			// 
			// classicGameCtrl
			// 
			this.classicGameCtrl.Location = new System.Drawing.Point(1, 3);
			this.classicGameCtrl.Name = "classicGameCtrl";
			this.classicGameCtrl.SelectedIO = null;
			this.classicGameCtrl.Size = new System.Drawing.Size(735, 656);
			this.classicGameCtrl.TabIndex = 1;
			// 
			// Form1
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.ClientSize = new System.Drawing.Size(596, 450);
			this.Controls.Add(this.classicGameCtrl);
			this.Controls.Add(this.configurationCtrl);
			this.Name = "Form1";
			this.Text = "Form1";
			this.ResumeLayout(false);

		}

		#endregion

		private ConfigurationCtrl configurationCtrl;
		private ClassicGameCtrl classicGameCtrl;
	}
}

