using QuartetBackend;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetForm
{
	interface IIOProvider
	{
		ClassicQuarttet CurrentQuartet { get; set; }

		string InputPlayerCount();

		string InputPlayerName();
	}
}
