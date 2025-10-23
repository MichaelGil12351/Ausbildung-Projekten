using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public interface IQuarttet
    {
        void PreparationOfGame();
        void StartGame();
        void Round();
        void InitPlayer();

        void Play();
        Player GetWinner();
        Player SelectPlayer();
        void AskForCard();
    }
}
