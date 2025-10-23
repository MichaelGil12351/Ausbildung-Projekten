using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public abstract class Quarttet : IQuarttet
    {
        public int PlayerCount { get; set; }
        public IIOProvider SelectedIO { get; set; }
        protected List<DeckBase> DeckList { get; set; }
        protected AutoDeck m_autoDeck = new AutoDeck();
        protected List<Player> m_playerList = new List<Player>();
        protected List<Card> m_pileCards = new List<Card>();
        protected List<Card> m_listCards = new List<Card>();
        protected Player m_currentPlayer;
        protected Player m_askedPlayer;
        public List<Player> PlayerList { get { return m_playerList; } }
        public List<Card> ListCards { get { return m_listCards; } }
        public Player CurrentPlayer { get { return m_currentPlayer; } }
        public Player AskedPlayer { get { return m_askedPlayer; } }


        public void InitPlayer()
        {

            PlayerCount = SelectedIO.InputPlayerCount();
            for (int i = 1; i <= PlayerCount; i++)
            {
                String playerName = SelectedIO.InputPlayerName();
                m_playerList.Add(new Player(playerName));
            }
        }
        public abstract void AskForCard();
        public abstract void StartGame();
        public abstract void PreparationOfGame();
        public abstract void Round();
        public abstract void Play();
        public abstract Player GetWinner();
        public abstract Player SelectPlayer();
    }
}
