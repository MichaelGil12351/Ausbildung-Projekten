using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public class Player
    {
        private List<Card> m_handcards = new List<Card>();
        public List<Card> HandCards { get { return m_handcards; } set { } }
        public String Name { get; set; }

        private int m_QuarttetCountGromPlayer;
        public int QuarttetCountFromPlayer { get { return m_QuarttetCountGromPlayer; } set { } }
        public Player(string name)
        {

            this.Name = name;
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

