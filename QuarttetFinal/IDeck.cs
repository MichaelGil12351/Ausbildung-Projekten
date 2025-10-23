using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public interface IDeck
	{
		/// <summary>
		/// 
		/// </summary>
		string NameOfDeck { get; set; }
		/// <summary>
		/// 
		/// </summary>
		List<Card> CardsOfDeck { get; set; }
	}
}
