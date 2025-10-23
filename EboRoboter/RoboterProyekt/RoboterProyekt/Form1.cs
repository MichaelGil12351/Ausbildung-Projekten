using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace RoboterProyekt
{
	public partial class Form1 : Form
	{
		private const int m_rectangleSize = 20;
		Warehouse m_lager;
		private Timer m_moveTimer;
		private bool m_returningToStart = false;
		private int m_currentSearchX = 0;
		public enum TaskType
		{
			ZweiteAufgabe,
			DritteAufgabe,
			VierteAufgabe,
			FuenteAufgabe,
			SechsteAufgabe,
		}
		public Form1()
		{
			m_lager = new Warehouse(0, 0);
			InitializeComponent();
			for (int i = 0; i < m_lager.SizeY; i++)
			{
				comboBoxX.Items.Add(i);
				comboBoxY.Items.Add(i);
			}
			pnlHome.BringToFront();
			lblAufgabe.Visible = false;
			this.Text = "EBO";
			InitializeComboBoxType();
			m_moveTimer = new Timer();
			m_moveTimer.Interval = 150;
			m_moveTimer.Tick += SortFileRobot;
			btnGoToPosition.Click += BtnGoToPosition_Click;
			comboBoxListTasks.SelectedIndexChanged += comboBoxTaskType_SelectedIndexChanged;
			ResetControlsVisibility();
		}
		private void InitializeComboBoxType()
		{
			comboBoxListTasks.Items.Clear();
			comboBoxListTasks.Items.Add("");
			List<TaskType> panelTypes = Enum.GetValues(typeof(TaskType)).Cast<TaskType>().ToList();
			comboBoxListTasks.Items.AddRange(panelTypes.Cast<object>().ToArray());
			comboBoxListTasks.SelectedIndex = 0;
		}
		private void comboBoxTaskType_SelectedIndexChanged(object sender, EventArgs e)
		{
			if (comboBoxListTasks.SelectedItem is TaskType selectedTaskType)
			{
				Panel panel1 = InitPanel(selectedTaskType);
				Controls.Add(panel1);
				panel1.BringToFront();
			}
			else
			{
				MessageBox.Show("Error. Bitte Wählen Sie ein Element aus der liste aus");
			}
		}
		private Panel CreatePanelAndLager(int boxCount, bool addWalls)
		{
			Panel panel1 = new Panel
			{
				Location = new Point(0, 40),
				Size = new Size(m_lager.SizeY * m_rectangleSize, m_lager.SizeX * m_rectangleSize),
				BackColor = Color.Silver
			};

			m_moveTimer.Interval = 150;
			m_lager.InitializeField(m_lager.SizeX, m_lager.SizeY);

			if (boxCount > 0)
			{
				m_lager.AddRandomBoxesx(boxCount);
			}
			if (addWalls)
			{
				m_lager.AddRandomWalls();
			}
			panel1.Paint += Panel_Paintx;
			pictureBoxRobot.Visible = true;
			pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
			panel1.Invalidate();
			return panel1;
		}

		private Panel ZweiteAufgabeCreate()
		{
			return CreatePanelAndLager(6, false);
		}
		private Panel DritteAufgabeCreate()
		{
			Panel panelThree = CreatePanelAndLager(0, false);
			m_lager.AddRandomBoxes();
			return panelThree;

		}
		private Panel VierteAufgabeCreate()
		{
			Panel panelFour = CreatePanelAndLager(0, false);
			m_lager.AddConnectedBoxes(40);
			return panelFour;
		}
		private Panel FuenteAufgabeCreate()
		{
			Panel panelFive = CreatePanelAndLager(0, true);
			m_lager.AddRandomBoxes();
			return panelFive;
		}
		private Panel SechsteAufgabeCreate()
		{
			Panel panelSix = CreatePanelAndLager(0, true);
			m_lager.AddRandomBoxes();
			return panelSix;
		}
		private Panel InitPanel(TaskType tasktype)
		{
			
			ResetControlsVisibility();
			switch (tasktype)
			{
				case TaskType.ZweiteAufgabe:
					panel = ZweiteAufgabeCreate();
					lblAufgabeTxt.Text = "In einer Reihe des Lagers sind Kisten abgestellt worden. EBO\nsoll beginnend auf einem Startfeld am Anfangn der Reihe alle Kisten einsammeln und auf das Startfeld transportieren.\r\nRandbedingung: In der Reihe stehen insgesamt maximal \n9 Kisten.";
					pnlHome.Visible = false;	
					btnSortFile.Visible = true;
					break;
				case TaskType.DritteAufgabe:
					panel = DritteAufgabeCreate();
					lblAufgabeTxt.Text = "In mehreren nebeneinander liegenden Gängen des Lagers\nliegen wahllos Kisten verteilt. EBOs Aufgabe ist es nun,\nin jeder Reihe die Kisten an den Anfang der Reihe zu stellen.\nDazu lernt EBO zu erkennen, ob an seiner Position keine\nweiteren Kisten abgestellt werden können.";
					btnAllSort.Visible = true;
					break;
				case TaskType.VierteAufgabe:
					panel = VierteAufgabeCreate();
					btn4.Visible = true;
					lblPosition.Visible = true;
					pnlPositionX.Visible = true;
					pnlPositionY.Visible = true;
					comboBoxX.Visible = true;
					comboBoxY.Visible = true;
					btnGoToPosition.Visible = true;
					lblAufgabeTxt.Text = "Im Lager steht eine Reihe von Kisten. EBO steht am Ende der\nReihe und soll den Kisten folgen bis das nandere Ende der\nKistenreihe erreicht ist.";
					break;
				case TaskType.FuenteAufgabe:
					panel = FuenteAufgabeCreate();
					lblAufgabeTxt.Text = "EBO soll im Lager eine vorgegebene absolute Position\nansteuern. Auf dem Weg dorthin soll er um Wände \nherum fahren. Möglich ist natürlich, dass er die Position nicht\nerreichen kann.";
					lblPosition.Visible = true;
					pnlPositionX.Visible = true;
					pnlPositionY.Visible = true;
					comboBoxX.Visible = true;
					comboBoxY.Visible = true;
					btnGoToPosition.Visible = true;
					break;
				case TaskType.SechsteAufgabe:
					panel = SechsteAufgabeCreate();
					lblAufgabeTxt.Text = "Ein zufällig mit Kisten und Wänden bestücktes Lager soll\nkomplett aufgeräumt werden, d.h. alle Kisten sollen automatisch\neingesammelt und beginnend bei der Koordinate [0;0]\ngestapelt werden.In der oberen Reihe des Lagers dürfen dabei\nkeine Wände stehen.Alle Positionen im Lager müssen für EBO\nerreichbar sein.";
					button1.Visible = true;
					break;
			}
			panel.Paint += Panel_Paintx;
			pictureBoxRobot.Visible = true;
			pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
			panel.Controls.Add(pictureBoxRobot);
			return panel;
		}
		private void ResetControlsVisibility()
		{
			button1.Visible=false;
			btn4.Visible = false;
			btnAllSort.Visible = false;
			btnGoToPosition.Visible = false;
			btnSortFile.Visible = false;
			pnlPositionX.Visible = false;
			pnlPositionY.Visible = false;
			lblPosition.Visible = false;
			comboBoxX.Visible = false;
			comboBoxY.Visible = false;
		}
		private void BtnGoToPosition_Click(object sender, EventArgs e)
		{
			int targetX = (int)comboBoxX.SelectedItem;
			int targetY = (int)comboBoxY.SelectedItem;
			MoveRobotToPositionAsync(targetX, targetY);
		}
		private void btnClearAndStack_Click(object sender, EventArgs e)
		{
			ClearAndStackBoxes();
		}
		private async void ClearAndStackBoxes()
		{

			for (int row = 0; row < m_lager.SizeX; row++)
			{
				for (int col = 0; col < m_lager.SizeY; col++)
				{

					if (m_lager.Field[row, col].HasBox)
					{
						await MoveRobotToPositionAsync(col, row);
						m_lager.robot.PickBox(m_lager.Field[row, col]);
						m_lager.Field[row, col].HasBox = false;
						pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
						panel.Invalidate();
						await Task.Delay(100);
						await MoveRobotToPositionAsync(0, 0);
						m_lager.robot.LetBox(m_lager.Field[0, 0], m_lager);
						pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
						panel.Invalidate();
						await Task.Delay(100);
					}
				}
			}
			MessageBox.Show("Das Lager wurde erfolgreich aufgeräumt und alle Kisten wurden bei [0,0] gestapelt.", "Fertig", MessageBoxButtons.OK, MessageBoxIcon.Information);
		}
		private async Task MoveRobotToPositionAsync(int targetX, int targetY)
		{
			if (m_lager.Field[targetY, targetX].IsWall)
			{
				MessageBox.Show("Es gibt ein Hindernise dort.", "Error", MessageBoxButtons.OK, MessageBoxIcon.Warning);
				return;
			}
			Queue<Point> queue = new Queue<Point>();
			HashSet<Point> visited = new HashSet<Point>();
			Dictionary<Point, Point> cameFrom = new Dictionary<Point, Point>();

			Point start = new Point(m_lager.robot.PositionX, m_lager.robot.PositionY);
			queue.Enqueue(start);
			visited.Add(start);

			bool found = false;

			while (queue.Count > 0)
			{
				Point current = queue.Dequeue();

				if (current.X == targetX && current.Y == targetY)
				{
					found = true;
					break;
				}

				foreach (Point neighbor in GetNeighbors(current))
				{
					if (!visited.Contains(neighbor) && IsValidPosition(neighbor.Y, neighbor.X))
					{
						queue.Enqueue(neighbor);
						visited.Add(neighbor);
						cameFrom[neighbor] = current;
					}
				}
			}
			if (found)
			{
				List<Point> path = ReconstructPath(new Point(targetX, targetY), cameFrom);
				foreach (Point step in path)
				{
					MoveRobotTo(step);
					await Task.Delay(100);
				}
			}
		}
		private List<Point> GetNeighbors(Point position)
		{
			List<Point> neighbors = new List<Point>
	 {
		  new Point(position.X + 1, position.Y), // Rechts
        new Point(position.X - 1, position.Y), // Links
        new Point(position.X, position.Y + 1), // Unten
        new Point(position.X, position.Y - 1)  // Oben
    };

			return neighbors;
		}

		private List<Point> ReconstructPath(Point end, Dictionary<Point, Point> cameFrom)
		{
			List<Point> path = new List<Point>();
			Point current = end;

			while (cameFrom.ContainsKey(current))
			{
				path.Add(current);
				current = cameFrom[current];
			}

			path.Reverse();
			return path;
		}

		private bool IsValidPosition(int y, int x)
		{
			if (x < 0 || x >= m_lager.Field.GetLength(1) || y < 0 || y >= m_lager.Field.GetLength(0))
				return false;
			return !m_lager.Field[y, x].IsWall;
		}

		private void SortFileRobot(object sender, EventArgs e)
		{
			if (!m_returningToStart)
			{
				if (!m_lager.robot.IsCarryingBox())
				{
					Field currentField = m_lager.Field[m_lager.robot.PositionY, m_lager.robot.PositionX];
					if (currentField.HasBox)
					{
						m_lager.robot.PickBox(currentField);
						m_returningToStart = true;
					}
					else
					{
						if (m_lager.robot.PositionX < m_lager.SizeY - 1)
						{
							m_lager.robot.MoveRight();
						}
						else
						{
							m_returningToStart = true;
						}
					}
				}
			}
			else
			{
				if (m_lager.robot.PositionX > 0)
				{
					m_lager.robot.MoveLeft();
				}

				else if (m_lager.robot.IsCarryingBox())
				{
					int currentRow = m_lager.robot.PositionY;
					Field startField = m_lager.Field[currentRow, 0];
					m_lager.robot.LetBox(startField, m_lager);
					m_returningToStart = false;
					m_currentSearchX++;
					if (m_currentSearchX >= m_lager.SizeY)
					{
						m_moveTimer.Stop();
					}
					if (!AreThereBoxesInRow(m_lager.robot.PositionX))
					{
						m_returningToStart = true;
						m_moveTimer.Stop();
					}
					else
					{
						m_lager.robot.PositionX = m_currentSearchX;
						m_currentSearchX = 0;
					}
				}
				else
				{
					m_moveTimer.Stop();
				}
			}
			pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
		}
		private bool AreThereBoxesInRow(int rowIndex)
		{
			for (int colIndex = 0; colIndex < m_lager.Field.GetLength(1); colIndex++)
			{
				if (m_lager.Field[rowIndex, colIndex].HasBox)
				{
					return true;
				}
			}
			return false;
		}
		private void btnSort_Click(object sender, EventArgs e)
		{
			StartRobotMovement();
		}
		private void StartRobotMovement()
		{
			m_currentSearchX = 0;
			m_returningToStart = false;
			m_moveTimer.Interval = 150;
			m_moveTimer.Start();
		}
		private void FollowAndCollectBoxes(object sender, EventArgs e)
		{
			int currentX = m_lager.robot.PositionX;
			int currentY = m_lager.robot.PositionY;
			bool foundBox = true;
			while (foundBox)
			{
				foundBox = false;
				if (m_lager.Field[currentY, currentX].HasBox)
				{
					m_lager.robot.PickBox(m_lager.Field[currentY, currentX]);
					m_lager.Field[currentY, currentX].HasBox = false;
				}
				if (currentX + 1 < m_lager.Field.GetLength(1) && m_lager.Field[currentY, currentX + 1].HasBox)
				{
					m_lager.robot.MoveRight();
					currentX++;
					foundBox = true;
				}
				else if (currentX - 1 >= 0 && m_lager.Field[currentY, currentX - 1].HasBox)
				{
					m_lager.robot.MoveLeft();
					currentX--;
					foundBox = true;
				}
				else if (currentY + 1 < m_lager.Field.GetLength(0) && m_lager.Field[currentY + 1, currentX].HasBox)
				{
					m_lager.robot.MoveDown();
					currentY++;
					foundBox = true;
				}
				else if (currentY - 1 >= 0 && m_lager.Field[currentY - 1, currentX].HasBox)
				{
					m_lager.robot.MoveUp();
					currentY--;
					foundBox = true;
				}
				pictureBoxRobot.Location = new Point(currentX * m_rectangleSize, currentY * m_rectangleSize);
				panel.Invalidate();
			}
			MessageBox.Show("Es gibt kein Box mehr", "Ende", MessageBoxButtons.OK, MessageBoxIcon.Information);
		}
		private void MoveRobotTo(Point position)
		{

			if (position.X > m_lager.robot.PositionX) m_lager.robot.MoveRight();
			else if (position.X < m_lager.robot.PositionX) m_lager.robot.MoveLeft();
			else if (position.Y > m_lager.robot.PositionY) m_lager.robot.MoveDown();
			else if (position.Y < m_lager.robot.PositionY) m_lager.robot.MoveUp();

			pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
			panel.Invalidate();
		}
		private void btnSortWarehouse_Click(object sender, EventArgs e)
		{
			SortLager();
		}
		private async void SortLager() /* async heißt,der Code funktioniert gleichzeitig */
		{
			for (int row = 0; row < m_lager.SizeX; row++)
			{
				for (int col = 0; col < m_lager.SizeY; col++)
				{
					if (m_lager.Field[row, col].HasBox)
					{
						await MoveRobotToPositionAsync(col, row);
						m_lager.robot.PickBox(m_lager.Field[row, col]);
						pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
						panel.Invalidate();
						Application.DoEvents();
						await MoveRobotToPositionAsync(0, row);
						m_lager.robot.LetBox(m_lager.Field[row, 0], m_lager);
						pictureBoxRobot.Location = new Point(m_lager.robot.PositionX * m_rectangleSize, m_lager.robot.PositionY * m_rectangleSize);
						panel.Invalidate();
						Application.DoEvents();
						await Task.Delay(100);
					}
				}
			}
			MessageBox.Show("Das Lager wurde erfolgreich sotiert.", "Fertig", MessageBoxButtons.OK, MessageBoxIcon.Information);
		}

		private void Panel_Paintx(object sender, PaintEventArgs e)
		{
			Graphics g = e.Graphics;
			for (int i = 0; i < m_lager.SizeX; i++)
			{
				for (int j = 0; j < m_lager.SizeY; j++)
				{
					Field field = m_lager.Field[i, j];
					int x = j * m_rectangleSize;
					int y = i * m_rectangleSize;
					Rectangle rect = new Rectangle(x, y, m_rectangleSize, m_rectangleSize);
					Color fillColor = field.HasBox ? Color.Blue : Color.White;
					if (field.IsWall)
					{
						fillColor = Color.Gray;
					}
					using (Brush brush = new SolidBrush(fillColor))
					{
						g.FillRectangle(brush, rect);
					}
					g.DrawRectangle(Pens.Black, rect);
				}
			}
		}
	}
}
