using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public abstract class Deck : IDeck
	{
		Random random = new Random();
		public string NameOfDeck { get; set; }

		private List<Card> m_cardOfDeck = new List<Card>();
		public List<Card> CardsOfDeck { get { return m_cardOfDeck; } set { } }

		public List<string> NameOfCards { get; set; }

		public abstract void InitDeck();

		public  void Shuffle()
		{
			int n = CardsOfDeck.Count;
			while (n > 1)
			{
				n--;
				int k = random.Next(n + 1);
				Card value = CardsOfDeck[k];
				CardsOfDeck[k] = CardsOfDeck[n];
				CardsOfDeck[n] = value;
			}
		}

		public void GetSizeOfDeck()
		{
			throw new NotImplementedException();
		}

		public List<string> GetValueOfCard()
		{
			throw new NotImplementedException();
		}
	}
}
