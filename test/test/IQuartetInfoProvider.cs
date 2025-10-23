using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public interface IQuartetInfoProvider
    {
        //Variant GetGameVariant();
        IDeck GetDeck();
        Player GetPlayer();
        List<Player> GetPlayerList();
        Card GetCard();
        //Category GetCategorySelected();
        Player GetCurrentPlayer();
        Player GetAskedPlayer();
        Player GetWinner();
        Player GetRecentlyRemovedPlayer();
        Player GetWinnerOfTheRound();
        Player GetLooserOfTheRound();
        bool GetPlayerHasTheCard();
        String GetSelectedIdentifier();
        Card GetAskedCard();
        int GetMinPlayerNumber();
        int GetMaxPlayerNumber();
    }
}
