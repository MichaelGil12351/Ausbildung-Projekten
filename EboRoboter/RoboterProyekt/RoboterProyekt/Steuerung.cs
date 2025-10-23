//////using System;
//////using System.Collections.Generic;
//////using System.Drawing;
//////using System.Linq;
//////using System.Text;
//////using System.Threading.Tasks;
//////using System.Windows.Forms;

////using RoboterProyekt;
////using System.Drawing;
////using System.Windows.Forms;
////using System;

////public partial class Form1 : Form
////{
////	private const int m_rectangleSize = 20;
////	Lager lager;
////	private Timer moveTimer;

////	public Form1()
////	{
////		lager = new Lager(0, 0);
////		InitializeComponent();
////		this.Text = "EBO";

////		moveTimer = new Timer();
////		moveTimer.Interval = 500;  // El robot se mueve cada 500ms
////		moveTimer.Tick += MoveRobotStep;
////	}

////	private void MoveRobotStep(object sender, EventArgs e)
////	{
////		// Verificar si el robot está en un campo con una caja
////		Field currentField = lager.Field[lager.robot.PositionY, lager.robot.PositionX];

////		if (!lager.robot.IsCarryingBox())
////		{
////			// Si no está cargando una caja, revisar si el campo actual tiene una
////			lager.robot.PickBox(currentField);
////		}

////		// Si el robot está en la última columna, muévete hacia arriba.
////		if (lager.robot.PositionX < 19 && !lager.robot.IsCarryingBox())
////		{
////			lager.robot.MoveRight(); // Se sigue moviendo a la derecha para buscar una caja
////		}
////		else if (lager.robot.IsCarryingBox() && lager.robot.PositionY > 0)
////		{
////			// Si tiene una caja y no está en la primera fila, sigue moviéndote hacia arriba.
////			lager.robot.MoveUp();
////		}
////		else if (lager.robot.IsCarryingBox() && lager.robot.PositionX > 0 && lager.robot.PositionY == 0)
////		{
////			// Si el robot está en la primera fila, comienza a moverse a la izquierda
////			lager.robot.MoveLeft();
////		}
////		else if (lager.robot.PositionX == 0 && lager.robot.PositionY == 0)
////		{
////			// Si llega a la posición inicial (0,0), deja la caja en la primera posición vacía.
////			PlaceBoxInFirstAvailableSlot();
////			moveTimer.Stop();
////		}

////		// Actualizar la posición del PictureBox del robot
////		pictureBoxRobot.Location = new Point(lager.robot.PositionX * m_rectangleSize, lager.robot.PositionY * m_rectangleSize);
////		panel.Invalidate(); // Repintar el panel
////	}

////	private void PlaceBoxInFirstAvailableSlot()
////	{
////		for (int x = 0; x < lager.SizeY; x++)
////		{
////			if (!lager.Field[0, x].HasBox)
////			{
////				// Encontrar la primera posición vacía en la fila 0
////				lager.Field[0, x].HasBox = true;
////				lager.robot.LetBox(lager.Field[0, x]);  // Deja la caja
////				break;
////			}
////		}
////	}

////	private void InitFiels(object sender, EventArgs e)
////	{
////		panel.Location = new Point(0, 0);
////		panel.Size = new Size(lager.SizeY * m_rectangleSize, lager.SizeX * m_rectangleSize);
////		panel.BackColor = Color.Silver;

////		lager.InitializeField();
////		lager.AddRandomBoxes(9); // Añadir 9 cajas aleatorias

////		panel.Paint += Panel_Paintx;
////		pictureBoxRobot.Visible = true;
////		panel.Invalidate(); // Repintar el panel
////	}

////	private void btnSort_Click(object sender, EventArgs e)
////	{
////		StartRobotMovement();
////	}

////	private void StartRobotMovement()
////	{
////		moveTimer.Start();  // Iniciar el movimiento del robot
////	}

////	private void Panel_Paint(object sender, PaintEventArgs e) // Dibujo de los campos
////	{
////		Graphics g = e.Graphics;

////		for (int i = 0; i < lager.SizeX; i++)
////		{
////			for (int j = 0; j < lager.SizeY; j++)
////			{
////				Field field = lager.Field[i, j];

////				int x = j * m_rectangleSize;
////				int y = i * m_rectangleSize;
////				Rectangle rect = new Rectangle(x, y, m_rectangleSize, m_rectangleSize);

////				// Pintar las cajas
////				Color fillColor = field.HasBox ? Color.Brown : Color.White;
////				using (Brush brush = new SolidBrush(fillColor))
////				{
////					g.FillRectangle(brush, rect);
////				}

////				g.DrawRectangle(Pens.Black, rect);
////			}
////		}
////	}

//using RoboterProyekt;
//using System.Drawing;
//using System.Windows.Forms;

//if (!returningToStart) // Si el robot está buscando cajas
//{
//	if (!lager.robot.IsCarryingBox())
//	{
//		// Revisar si el campo actual tiene una caja
//		Field currentField = lager.Field[lager.robot.PositionY, lager.robot.PositionX];
//		if (currentField.HasBox)
//		{
//			lager.robot.PickBox(currentField);
//			returningToStart = true; // Cambiar al modo de regreso al inicio
//		}
//		else
//		{
//			// Seguir buscando cajas a la derecha
//			if (lager.robot.PositionX < lager.SizeY - 1)
//			{
//				lager.robot.MoveRight();
//			}
//			else
//			{
//				// Si llega al final de la fila y no hay más cajas, detener
//				moveTimer.Stop();
//			}
//		}
//	}
//}
//else // Si el robot está regresando al inicio para dejar la caja
//{
//	if (lager.robot.PositionX > 0)
//	{
//		// Regresar a la izquierda hacia la posición (0,0)
//		lager.robot.MoveLeft();
//	}
//	else
//	{
//		// Dejar la caja en la posición inicial
//		Field startField = lager.Field[0, 0];
//		lager.robot.LetBox(startField);

//		// Después de dejar la caja, continuar buscando desde donde lo dejó
//		returningToStart = false; // Cambiar al modo de búsqueda de cajas

//		// Mover el robot a la siguiente posición en la fila para continuar buscando
//		currentSearchX++; // Avanza en la fila para seguir buscando
//		if (currentSearchX >= lager.SizeY)
//		{
//			// Si el robot ha revisado toda la fila, detener el movimiento
//			moveTimer.Stop();
//		}
//		else
//		{
//			// Mover el robot a la posición desde donde debe continuar la búsqueda
//			lager.robot.PositionX = currentSearchX;
//		}
//	}
//}

//// Actualizar la ubicación visual del robot (PictureBox)
//pictureBoxRobot.Location = new Point(lager.robot.PositionX * m_rectangleSize, lager.robot.PositionY * m_rectangleSize);
//panel.Invalidate();  // Repintar el panel
//    }