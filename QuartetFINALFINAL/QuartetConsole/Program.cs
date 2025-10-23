using QuartetBackend;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetConsole
{
	public class Program
	{
		static void Main(string[] args)
		{
			IIOProvider console = new ConsoleIO();
			IQuarttet quarttet = Quarttet.GetInstance(Quarttet.QuartetType.Classic, console);
			quarttet.PrePlay();
			quarttet.StartGame();
		}
	}
}
