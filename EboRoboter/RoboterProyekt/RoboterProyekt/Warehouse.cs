using System;
using System.Collections.Generic;
using System.Linq;

namespace RoboterProyekt
{
	internal class Warehouse
	{
		public static Warehouse CurrentLager { get; private set; }
		private const int ROWS = 20; 
		private const int COLUMNS = 20; 
		public int SizeX { get { return ROWS; } }
		public int SizeY { get { return COLUMNS; } }
		private Field[,] m_field = new Field[ROWS, COLUMNS];
		public  Field[,] Field { get { return m_field; } }
		public EBORoboter robot { get; set; }
		public Warehouse(int p_x, int p_y)
		{
			p_x = SizeX; 
			p_y = SizeY;
			CurrentLager = this;
		}
		public void InitializeField(int x, int y)
		{
			robot = new EBORoboter(0, 0, 1);
			for (int i = 0; i < x; i++)
			{
				for (int j = 0; j < y; j++)
				{
					m_field[i, j] = new Field(i, j);
				}
			}
		}
		public void AddRandomBoxesx(int p_Idx) 
		{
			Random random = new Random();
			int columns = m_field.GetLength(1); 
			int addedBoxes = 0;
			while (addedBoxes < p_Idx) 
			{
				int randomColumn = random.Next(columns); 

				if (!m_field[0, randomColumn].HasBox) 
				{
					m_field[0, randomColumn].HasBox = true;
					addedBoxes++;
				}
			}
		}
		public void AddRandomBoxes() 
		{
			Random random = new Random();
			int rows = m_field.GetLength(0);    
			int columns = m_field.GetLength(0); 
			int addedBoxes = 0;
			for (int col = 0; col< 80; col++)
			{
				int randomRow = random.Next(rows);       
				int randomColumn = random.Next(columns); 
				if (!m_field[randomRow, randomColumn].HasBox)  
				{
					m_field[randomRow, randomColumn].HasBox = true;
					addedBoxes++;
				}
			}
		}

		public void AddConnectedBoxes(int numberOfBoxes)
		{
			Random random = new Random();
			int rows = m_field.GetLength(0);
			int columns = m_field.GetLength(1);
			int addedBoxes = 0;
			int currentRow = random.Next(rows);
			int currentColumn = random.Next(columns);
			m_field[currentRow, currentColumn].HasBox = true;
			addedBoxes++;

			
			List<(int, int)> directions = new List<(int, int)> { (0, 1), (0, -1), (1, 0), (-1, 0) };
			(int, int) currentDirection = directions[random.Next(directions.Count)]; 

			while (addedBoxes < numberOfBoxes)
			{
				
				int nextRow = currentRow + currentDirection.Item1;
				int nextColumn = currentColumn + currentDirection.Item2;

				
				if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns && !m_field[nextRow, nextColumn].HasBox)
				{
					currentRow = nextRow;
					currentColumn = nextColumn;
					m_field[currentRow, currentColumn].HasBox = true;
					addedBoxes++;
				}
				else
				{
					List<(int, int)> availableDirections = directions
						 .Where(dir =>
							  currentRow + dir.Item1 >= 0 && currentRow + dir.Item1 < rows &&
							  currentColumn + dir.Item2 >= 0 && currentColumn + dir.Item2 < columns &&
							  !m_field[currentRow + dir.Item1, currentColumn + dir.Item2].HasBox)
						 .ToList();

					if (availableDirections.Count > 0)
					{
						
						currentDirection = availableDirections[random.Next(availableDirections.Count)];
					}
					else
					{
						break; 
					}
				}
			}
		}
		public void AddRandomWalls()
		{
			Random random = new Random();
			int rows = m_field.GetLength(0);  
			int columns = m_field.GetLength(0);  
			for (int col = 0; col < columns; col++)
			{
				bool wallPlaced = false;
				while (!wallPlaced)
				{
					int randomRow = random.Next(1, rows);  
					if (!m_field[randomRow, col].HasBox && !m_field[randomRow, col].IsWall)
					{
						m_field[randomRow, col].IsWall = true;
						wallPlaced = true;  
					}
				}
			}
		}
	}
}
