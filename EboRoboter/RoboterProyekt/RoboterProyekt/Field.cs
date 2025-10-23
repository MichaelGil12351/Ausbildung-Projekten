using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace RoboterProyekt
{
	internal class Field
	{

		public bool HasBox { get;  set; }
		public bool IsWall { get; set; }
		public int BoxCount { get; set; } = 0;
		public int X { get; set; }
		public int Y { get; set; }

		public Field(int x, int y)
		{
			X = x;
			Y = y;
			BoxCount = 0;
		}
	}
}
