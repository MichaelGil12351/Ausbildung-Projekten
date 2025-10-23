using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public interface IDeck
	{
		string NameOfDeck { get; set; }
		/// <summary>
		/// 
		/// </summary>
		List<Card> CardsOfDeck { get; set; }

		void InitDeck();

		void Shuffle();

		void GetSizeOfDeck();

		List<string> GetValueOfCard();
	}
}
