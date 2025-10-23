using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace RoboterProyekt
{
	internal class Lager
	{
		private const int ROWS = 20; // Número de filas
		private const int COLUMNS = 20; // Número de columnas
		private Field[,] grid; // Matriz de Fiels
		private const int cellSize = 20;
		public int SizeX { get { return ROWS; } }
		public int SizeY { get { return COLUMNS; } }
		public  Field[,] Grid { get { return grid; } }
		public EBORoboter robot { get; set; }
		public Lager(int p_x, int p_y /*Field[,] p_fields*/)
		{
			p_x = SizeX; 
			p_y = SizeY;
			//p_fields = grid;
		}

		private void InitializeGrid()
		{
			Random rand = new Random();
			for (int i = 0; i < ROWS; i++)
			{
				for (int j = 0; j < COLUMNS; j++)
				{
					// Asigna una posición (i, j) y un color aleatorio
					grid[i, j] = new Field(i, j);
				}
			}
		}
		void CreateFields()
		{
		}

		void PutWall(int p_x, int p_y)
		{
		}

		void PutBox(int p_x, int p_y)
		{
		}

		bool CheckBox(int p_x, int p_y, EBORoboter p_robot)
		{
			return true;
		}
	}
}
