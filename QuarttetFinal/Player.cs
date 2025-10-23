using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class Player
	{
		private List<Card> m_handcards = new List<Card>();
		public List<Card> HandCards { get { return m_handcards; } set { } }
		public string Name { get; set; }

		private int m_QuarttetCountFromPlayer;
		public int QuarttetCountFromPlayer { get { return m_QuarttetCountFromPlayer; } set { } }
		public Player(string name)
		{

			Name = name;
		}
		public List<Card> GetCards(int p_numCards, List<Card> p_cardList)
		{
			for (int i = 0; i < p_numCards; i++)
			{

				HandCards.Add(p_cardList.ElementAt(0));
				p_cardList.RemoveAt(0);
			}

			return HandCards;
		}
	}
}

