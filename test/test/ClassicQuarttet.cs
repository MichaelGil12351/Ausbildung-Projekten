using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public class ClassicQuarttet : Quarttet
    {
        int m_numOfPlayer;
        int C_QUARTTET_NUMBER = 4;
        List<Player> m_winnerList = new List<Player>();
        Player m_tmpWinner;
        public override void Play()
        {
            SelectedIO.SetGameCase(GameCasesEnum.WelcomeClassic);
            PreparationOfGame();
            StartGame();
        }
        public override void PreparationOfGame()
        {
            bool numberOfPlayerInputValide = false;
            m_autoDeck.InitDeck();
            m_autoDeck.Shuffle();
            bool isValidNumber = false;
            while (!isValidNumber)
            {                                   
                    m_numOfPlayer = SelectedIO.InputPlayerCount();
                    isValidNumber = true;      

            }
            int numberOfCardsForEachPlayer = m_autoDeck.getSize() / m_numOfPlayer;

            while (!numberOfPlayerInputValide)
            {
                if (m_numOfPlayer >= 2 && m_numOfPlayer <= 4)
                {
                    numberOfPlayerInputValide = true;
                }
                else
                {
                    bool m = false;
                    
                    m_numOfPlayer = SelectedIO.InputPlayerCount();
                    numberOfPlayerInputValide = false;
                }
            }

            for (int i = 0; i < m_numOfPlayer; i++)
            {

                string nameOfPlayer = SelectedIO.InputPlayerName();
                Player quarttetPlayer = new Player(nameOfPlayer);
                m_playerList.Add(quarttetPlayer);
                quarttetPlayer.GetCards(numberOfCardsForEachPlayer, m_autoDeck.CardsOfDeck);
            }
        }
        public override void StartGame()
        {
            m_currentPlayer = m_playerList[0];
            while (m_playerList.Count > 1)
            {
                Round();
            }
            GetWinner();
        }

        public override void Round()
        {

            SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
            ShowHandPlayer();
            m_askedPlayer = SelectPlayer();
            AskForCard();

            if (m_currentPlayer.HandCards.Count == 0)
            {
                m_winnerList.Add(m_currentPlayer);
                m_playerList.Remove(m_currentPlayer);
            }
        }

   

        public void ShowHandPlayer()
        {
            SelectedIO.SetGameCase(GameCasesEnum.PrintHandCards);
        }

        public override void AskForCard()
        {
            Boolean hadCard = false;
            string identifierToFind = SelectedIO.InputIdentifierChoice();
            for (int i = 0; i < m_askedPlayer.HandCards.Count; i++)
            {
                Card cardOfPlayer = m_askedPlayer.HandCards[i];
                if (cardOfPlayer.Identifier == identifierToFind)
                {
                    m_askedPlayer.HandCards.Remove(cardOfPlayer);
                    m_currentPlayer.HandCards.Add(cardOfPlayer);
                    SelectedIO.SetGameCase(GameCasesEnum.PlayerWonTheRound);
                    IsQuarttet(m_currentPlayer);
                    hadCard = true;
                    break;
                }

            }
            if (!hadCard)
            {
                SelectedIO.SetGameCase(GameCasesEnum.PlayerLoseTheRound);
                m_currentPlayer = m_askedPlayer;
            }
        }
        public override Player GetWinner()
        {
            foreach (Player winPlayerOfTheList in m_winnerList)
            {
                SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
                if (m_tmpWinner == null)
                {
                    m_tmpWinner = winPlayerOfTheList;
                }
                else
                {
                    if (winPlayerOfTheList.QuarttetCountFromPlayer > m_tmpWinner.QuarttetCountFromPlayer)
                    {
                        m_tmpWinner = winPlayerOfTheList;
                    }
                }
            }
            return m_tmpWinner;
        }
        public bool IsQuarttet(Player p_player)
        {
            bool isQuarttetOn = false;
            int counter = 0;
            List<Card> discardCardQuarttet = new List<Card>();
            foreach (String cardValues in m_autoDeck.ValueOfCard)
            {

                foreach (Card cardToCheck in p_player.HandCards)
                {
                    if (cardValues == cardToCheck.Identifier.Substring(0, 1))
                    {
                        counter++;
                        discardCardQuarttet.Add(cardToCheck);

                    }
                }
                if (counter == C_QUARTTET_NUMBER)
                {
                    for (int i = 0; i < discardCardQuarttet.Count; i++)
                    {   p_player.HandCards.Remove(discardCardQuarttet.ElementAt(i));
                    }

                    p_player.QuarttetCountFromPlayer++;
                    SelectedIO.SetGameCase(GameCasesEnum.Quarttet);
                    isQuarttetOn = true;

                }
                counter = 0;
                discardCardQuarttet.Clear();
            }
            return isQuarttetOn;
        }
        public override Player SelectPlayer()
        {
            bool validInput = false;
            int indexSelectedPlayer = 0;
            bool m = false;
            SelectedIO.SetGameCase(GameCasesEnum.PlayerListPrint);
            while (!validInput)
            {
                bool isInputALetter = false;
                while (!isInputALetter)
                    try
                    {
                        indexSelectedPlayer = SelectedIO.InputWhichPlayerToAsk() - 1;
                        isInputALetter = true;
                    }
                    catch (FormatException)
                    {
                        isInputALetter = false;
                    }
                if (indexSelectedPlayer < 0 || indexSelectedPlayer > m_numOfPlayer)
                {
                    Console.WriteLine("noooo");
                    SelectedIO.SetGameCase(GameCasesEnum.EingabeError);
                    continue;
                }
                else if (m_playerList.ElementAt(indexSelectedPlayer) == m_currentPlayer)
                {
                    Console.WriteLine("no");
                }
                else
                {
                    validInput = true;
                }
            }
            return m_playerList.ElementAt(indexSelectedPlayer);
        }
    }

}
