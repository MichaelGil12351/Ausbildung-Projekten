using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public class TrumpfQuarttet : Quarttet
    {
        int m_numOfPlayer;
        TrumpfDictionary m_dictionary = new TrumpfDictionary();
        List<TrumpfDictionary> m_listDictionary = new List<TrumpfDictionary>();
        List<Player> m_winnerList = new List<Player>();

        
        public override void Play()
        {
            SelectedIO.SetGameCase(GameCasesEnum.WelcomeTrumpf);
            PreparationOfGame();
            StartGame();

        }
        public override void PreparationOfGame()
        {
            bool numberOfPlayerInputValide = false;
            m_listDictionary.Add(m_dictionary);
            m_autoDeck.InitDeckTrumpf();
            m_autoDeck.Shuffle();
            m_numOfPlayer = SelectedIO.InputPlayerCount();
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
            while (!(m_currentPlayer.HandCards == null))
            {
                Round();
            }
        }

        public override void Round()
        {
            SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
            SelectedIO.SetGameCase(GameCasesEnum.ShowFirstCard);
            AskForCard();

            if (m_currentPlayer.HandCards.Count == 0)
            {
                m_winnerList.Add(m_currentPlayer);
                m_playerList.Remove(m_currentPlayer);
            }
        }
        public override void AskForCard()
        {
            Card cardOfCurrentPlayer = CurrentPlayer.HandCards.First();
            string selectedIdentifierFromPlayer = SelectedIO.InputValueOfCard();
            int valueToCompare = 0;
            foreach (var categoryValue in cardOfCurrentPlayer.CategoryList)
            {
                if (selectedIdentifierFromPlayer == categoryValue.Name)
                {
                    valueToCompare = categoryValue.Value;
                }

            }
            m_askedPlayer = SelectPlayer();
            Card cardToCompare = m_askedPlayer.HandCards.First();
            foreach (var categoryValueAskedPlayer in cardToCompare.CategoryList)
            {
                if (selectedIdentifierFromPlayer == categoryValueAskedPlayer.Name)
                {
                    if (valueToCompare > categoryValueAskedPlayer.Value)
                    {
                        SelectedIO.SetGameCase(GameCasesEnum.CurrentPlayer);
                        SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
                        m_currentPlayer.HandCards.Remove(cardOfCurrentPlayer);
                        m_currentPlayer.HandCards.Add(cardToCompare);
                        m_askedPlayer.HandCards.Remove(cardToCompare);
                        m_currentPlayer.HandCards.Add(cardOfCurrentPlayer);
                    }
                    else if (valueToCompare == categoryValueAskedPlayer.Value)
                    {
                        SelectedIO.SetGameCase(GameCasesEnum.Draw);
                    }
                    else
                    {
                        SelectedIO.SetGameCase(GameCasesEnum.AskedPlayer);
                        SelectedIO.SetGameCase(GameCasesEnum.WinTheGame);
                        m_currentPlayer = m_askedPlayer;
                    }
                }
            }
        }
        
        public override Player SelectPlayer()
        {
            bool validInput = false;
            int indexSelectedPlayer = 0;
            bool m = false;
            indexSelectedPlayer = 0;
            SelectedIO.SetGameCase(GameCasesEnum.PlayerListPrint);
            while (!validInput)
            {
                bool isValidInput = false;                                            
               while (!isValidInput)
                    try
                    {
                        indexSelectedPlayer = SelectedIO.InputWhichPlayerToAsk() - 1;
                        isValidInput = true;
                    }
                    catch (FormatException)
                    {
                        SelectedIO.SetGameCase(GameCasesEnum.InputError);
                        isValidInput = false;
                    }

                if (indexSelectedPlayer < 0 || indexSelectedPlayer > m_numOfPlayer)
                {
                    SelectedIO.SetGameCase(GameCasesEnum.InputError);
                    continue;
                }

                else if (m_playerList.ElementAt(indexSelectedPlayer) == m_currentPlayer)
                {
                    SelectedIO.SetGameCase(GameCasesEnum.InputError);
                }
                else
                {
                    validInput = true;
                }

            }
            return m_playerList.ElementAt(indexSelectedPlayer);
        }   

        public override Player GetWinner()
        {
            throw new NotImplementedException();
        }

       
    }


    
}

