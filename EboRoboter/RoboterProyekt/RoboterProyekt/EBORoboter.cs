using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace RoboterProyekt
{
	internal class EBORoboter
	{
		private int x,y;
		public int PositionX { get;  set; }
		public int PositionY { get;  set; }
		private bool isCarryingBox;
		int stepSize;
		public EBORoboter(int	p_x, int p_y ,int p_stepSize)
		{
			int x = p_x;
			int y = p_y;
			stepSize = p_stepSize;
		}
		public void LetBox(Field field, Warehouse warehouse)
		{
			if (isCarryingBox)
			{
				
				if (field.BoxCount < 9)
				{
					field.HasBox = true;
					field.BoxCount++;  
					isCarryingBox = false;
				}
				else
				{
					int nextColumn = field.X + 1;
					if (nextColumn < warehouse.SizeY)  
					{
						Field nextField = warehouse.Field[field.Y, nextColumn];
						LetBox(nextField, warehouse);  
					}
					else
					{
						Console.WriteLine("kein platz mehr haha.");
					}
				}
			}
		}
		public void MoveRight()
		{
			if (x < Warehouse.CurrentLager.SizeX - 1)
				x++;
			PositionX += stepSize;
			
		}
		public void MoveLeft()
		{
			if (x > 0)
				x--;
			PositionX -= stepSize;
		}
		public void MoveUp()
		{
			if (y > 0)
				y--;
			PositionY -= stepSize;
		}
		public void MoveDown()
		{
			if (y < Warehouse.CurrentLager.SizeY - 1)
				y++;
			PositionY += stepSize;
		}
		public void PickBox(Field field)
		{
			if (field.HasBox && !isCarryingBox)
			{
				field.HasBox = false;   
				isCarryingBox = true;   
			}
		}
		public bool IsCarryingBox()
		{
			return isCarryingBox;
		}
		
	}
}
