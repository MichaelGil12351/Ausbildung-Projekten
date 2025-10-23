namespace RoboterProyekt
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
			System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(Form1));
			this.groupBox1 = new System.Windows.Forms.GroupBox();
			this.button1 = new System.Windows.Forms.Button();
			this.btnAllSort = new System.Windows.Forms.Button();
			this.btn4 = new System.Windows.Forms.Button();
			this.lblPosition = new System.Windows.Forms.Label();
			this.btnGoToPosition = new System.Windows.Forms.Button();
			this.pnlPositionY = new System.Windows.Forms.Label();
			this.pnlPositionX = new System.Windows.Forms.Label();
			this.comboBoxX = new System.Windows.Forms.ComboBox();
			this.comboBoxY = new System.Windows.Forms.ComboBox();
			this.btnSortFile = new System.Windows.Forms.Button();
			this.comboBoxListTasks = new System.Windows.Forms.ComboBox();
			this.pnlAufgabe = new System.Windows.Forms.Panel();
			this.lblAufgabeTxt = new System.Windows.Forms.Label();
			this.lblAufgabe = new System.Windows.Forms.Label();
			this.pnlHome = new System.Windows.Forms.Panel();
			this.panel = new System.Windows.Forms.Panel();
			this.pictureBoxRobot = new System.Windows.Forms.PictureBox();
			this.groupBox1.SuspendLayout();
			this.pnlAufgabe.SuspendLayout();
			this.panel.SuspendLayout();
			((System.ComponentModel.ISupportInitialize)(this.pictureBoxRobot)).BeginInit();
			this.SuspendLayout();
			// 
			// groupBox1
			// 
			this.groupBox1.Controls.Add(this.button1);
			this.groupBox1.Controls.Add(this.btnAllSort);
			this.groupBox1.Controls.Add(this.btn4);
			this.groupBox1.Controls.Add(this.lblPosition);
			this.groupBox1.Controls.Add(this.btnGoToPosition);
			this.groupBox1.Controls.Add(this.pnlPositionY);
			this.groupBox1.Controls.Add(this.pnlPositionX);
			this.groupBox1.Controls.Add(this.comboBoxX);
			this.groupBox1.Controls.Add(this.comboBoxY);
			this.groupBox1.Controls.Add(this.btnSortFile);
			this.groupBox1.Location = new System.Drawing.Point(204, 469);
			this.groupBox1.Name = "groupBox1";
			this.groupBox1.Size = new System.Drawing.Size(387, 95);
			this.groupBox1.TabIndex = 0;
			this.groupBox1.TabStop = false;
			// 
			// button1
			// 
			this.button1.Location = new System.Drawing.Point(11, 41);
			this.button1.Name = "button1";
			this.button1.Size = new System.Drawing.Size(75, 23);
			this.button1.TabIndex = 12;
			this.button1.Text = "GO";
			this.button1.UseVisualStyleBackColor = true;
			this.button1.Click += new System.EventHandler(this.btnClearAndStack_Click);
			// 
			// btnAllSort
			// 
			this.btnAllSort.Location = new System.Drawing.Point(136, 27);
			this.btnAllSort.Name = "btnAllSort";
			this.btnAllSort.Size = new System.Drawing.Size(91, 50);
			this.btnAllSort.TabIndex = 11;
			this.btnAllSort.Text = "allsotieren";
			this.btnAllSort.UseVisualStyleBackColor = true;
			this.btnAllSort.Click += new System.EventHandler(this.btnSortWarehouse_Click);
			// 
			// btn4
			// 
			this.btn4.Location = new System.Drawing.Point(270, 40);
			this.btn4.Name = "btn4";
			this.btn4.Size = new System.Drawing.Size(75, 23);
			this.btn4.TabIndex = 9;
			this.btn4.Text = "GO";
			this.btn4.UseVisualStyleBackColor = true;
			this.btn4.Click += new System.EventHandler(this.FollowAndCollectBoxes);
			// 
			// lblPosition
			// 
			this.lblPosition.AutoSize = true;
			this.lblPosition.Location = new System.Drawing.Point(126, 11);
			this.lblPosition.Name = "lblPosition";
			this.lblPosition.Size = new System.Drawing.Size(84, 13);
			this.lblPosition.TabIndex = 8;
			this.lblPosition.Text = "Select a Potition";
			// 
			// btnGoToPosition
			// 
			this.btnGoToPosition.Location = new System.Drawing.Point(190, 27);
			this.btnGoToPosition.Name = "btnGoToPosition";
			this.btnGoToPosition.Size = new System.Drawing.Size(38, 48);
			this.btnGoToPosition.TabIndex = 7;
			this.btnGoToPosition.Text = "OK";
			this.btnGoToPosition.UseVisualStyleBackColor = true;
			// 
			// pnlPositionY
			// 
			this.pnlPositionY.AutoSize = true;
			this.pnlPositionY.Location = new System.Drawing.Point(106, 59);
			this.pnlPositionY.Name = "pnlPositionY";
			this.pnlPositionY.Size = new System.Drawing.Size(14, 13);
			this.pnlPositionY.TabIndex = 6;
			this.pnlPositionY.Text = "Y";
			// 
			// pnlPositionX
			// 
			this.pnlPositionX.AutoSize = true;
			this.pnlPositionX.Location = new System.Drawing.Point(106, 35);
			this.pnlPositionX.Name = "pnlPositionX";
			this.pnlPositionX.Size = new System.Drawing.Size(14, 13);
			this.pnlPositionX.TabIndex = 5;
			this.pnlPositionX.Text = "X";
			// 
			// comboBoxX
			// 
			this.comboBoxX.FormattingEnabled = true;
			this.comboBoxX.Location = new System.Drawing.Point(129, 27);
			this.comboBoxX.Name = "comboBoxX";
			this.comboBoxX.Size = new System.Drawing.Size(56, 21);
			this.comboBoxX.TabIndex = 4;
			// 
			// comboBoxY
			// 
			this.comboBoxY.FormattingEnabled = true;
			this.comboBoxY.Location = new System.Drawing.Point(129, 54);
			this.comboBoxY.Name = "comboBoxY";
			this.comboBoxY.Size = new System.Drawing.Size(55, 21);
			this.comboBoxY.TabIndex = 3;
			// 
			// btnSortFile
			// 
			this.btnSortFile.Location = new System.Drawing.Point(136, 33);
			this.btnSortFile.Name = "btnSortFile";
			this.btnSortFile.Size = new System.Drawing.Size(75, 37);
			this.btnSortFile.TabIndex = 2;
			this.btnSortFile.Text = "Sort File";
			this.btnSortFile.UseVisualStyleBackColor = true;
			this.btnSortFile.Click += new System.EventHandler(this.btnSort_Click);
			// 
			// comboBoxListTasks
			// 
			this.comboBoxListTasks.FormattingEnabled = true;
			this.comboBoxListTasks.Location = new System.Drawing.Point(287, 14);
			this.comboBoxListTasks.Name = "comboBoxListTasks";
			this.comboBoxListTasks.Size = new System.Drawing.Size(121, 21);
			this.comboBoxListTasks.TabIndex = 2;
			// 
			// pnlAufgabe
			// 
			this.pnlAufgabe.Controls.Add(this.lblAufgabeTxt);
			this.pnlAufgabe.Controls.Add(this.lblAufgabe);
			this.pnlAufgabe.Location = new System.Drawing.Point(425, 41);
			this.pnlAufgabe.Name = "pnlAufgabe";
			this.pnlAufgabe.Size = new System.Drawing.Size(352, 380);
			this.pnlAufgabe.TabIndex = 14;
			// 
			// lblAufgabeTxt
			// 
			this.lblAufgabeTxt.AutoSize = true;
			this.lblAufgabeTxt.Location = new System.Drawing.Point(15, 46);
			this.lblAufgabeTxt.Name = "lblAufgabeTxt";
			this.lblAufgabeTxt.Size = new System.Drawing.Size(0, 13);
			this.lblAufgabeTxt.TabIndex = 1;
			// 
			// lblAufgabe
			// 
			this.lblAufgabe.AutoSize = true;
			this.lblAufgabe.Location = new System.Drawing.Point(109, 10);
			this.lblAufgabe.Name = "lblAufgabe";
			this.lblAufgabe.Size = new System.Drawing.Size(57, 13);
			this.lblAufgabe.TabIndex = 0;
			this.lblAufgabe.Text = "AUFGABE";
			// 
			// pnlHome
			// 
			this.pnlHome.BackgroundImage = ((System.Drawing.Image)(resources.GetObject("pnlHome.BackgroundImage")));
			this.pnlHome.Location = new System.Drawing.Point(3, 138);
			this.pnlHome.Name = "pnlHome";
			this.pnlHome.Size = new System.Drawing.Size(786, 446);
			this.pnlHome.TabIndex = 15;
			// 
			// panel
			// 
			this.panel.Controls.Add(this.pictureBoxRobot);
			this.panel.Location = new System.Drawing.Point(12, 41);
			this.panel.Name = "panel";
			this.panel.Size = new System.Drawing.Size(387, 387);
			this.panel.TabIndex = 16;
			// 
			// pictureBoxRobot
			// 
			this.pictureBoxRobot.Image = ((System.Drawing.Image)(resources.GetObject("pictureBoxRobot.Image")));
			this.pictureBoxRobot.Location = new System.Drawing.Point(0, 0);
			this.pictureBoxRobot.Name = "pictureBoxRobot";
			this.pictureBoxRobot.Size = new System.Drawing.Size(20, 20);
			this.pictureBoxRobot.SizeMode = System.Windows.Forms.PictureBoxSizeMode.StretchImage;
			this.pictureBoxRobot.TabIndex = 0;
			this.pictureBoxRobot.TabStop = false;
			this.pictureBoxRobot.Visible = false;
			// 
			// Form1
			// 
			this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
			this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
			this.BackColor = System.Drawing.SystemColors.ButtonFace;
			this.ClientSize = new System.Drawing.Size(789, 587);
			this.Controls.Add(this.pnlHome);
			this.Controls.Add(this.panel);
			this.Controls.Add(this.pnlAufgabe);
			this.Controls.Add(this.comboBoxListTasks);
			this.Controls.Add(this.groupBox1);
			this.ForeColor = System.Drawing.SystemColors.ControlText;
			this.Name = "Form1";
			this.Text = "Form1";
			this.groupBox1.ResumeLayout(false);
			this.groupBox1.PerformLayout();
			this.pnlAufgabe.ResumeLayout(false);
			this.pnlAufgabe.PerformLayout();
			this.panel.ResumeLayout(false);
			((System.ComponentModel.ISupportInitialize)(this.pictureBoxRobot)).EndInit();
			this.ResumeLayout(false);

		}

		#endregion

		private System.Windows.Forms.GroupBox groupBox1;
		private System.Windows.Forms.Button btnSortFile;
		private System.Windows.Forms.Label lblPosition;
		private System.Windows.Forms.Button btnGoToPosition;
		private System.Windows.Forms.Label pnlPositionY;
		private System.Windows.Forms.Label pnlPositionX;
		private System.Windows.Forms.ComboBox comboBoxX;
		private System.Windows.Forms.ComboBox comboBoxY;
		private System.Windows.Forms.Button btn4;
		private System.Windows.Forms.Button btnAllSort;
		private System.Windows.Forms.ComboBox comboBoxListTasks;
		private System.Windows.Forms.Panel pnlAufgabe;
		private System.Windows.Forms.Label lblAufgabe;
		private System.Windows.Forms.Label lblAufgabeTxt;
		private System.Windows.Forms.Button button1;
		private System.Windows.Forms.Panel pnlHome;
		private System.Windows.Forms.Panel panel;
		private System.Windows.Forms.PictureBox pictureBoxRobot;
	}
}

