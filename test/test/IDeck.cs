using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public interface IDeck
    {
        String NameOfDeck { get; set; }
        List<Card> CardsOfDeck { get; set; }
    }
}
