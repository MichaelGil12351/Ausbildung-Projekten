using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public interface IIOProvider
    {
        IQuartetInfoProvider QuartetInfo { get; set; } //Implementation im Quartet  

        void SetGameCase(GameCasesEnum p_state);

        int InputPlayerCount();
        String InputPlayerName();
        
        //DeckID InputDeckChoice();
        
        //Variant InputVariantChoice();
       
        int InputWhichPlayerToAsk();
        
        int InputCategoryChoice();
       
        String InputIdentifierChoice();

        String InputValueOfCard();
       
        bool InputPlayAgain();
        
        void PressEnterToContinue();
    }
}
