using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public class Card
    {
        public String NameOfCard { get; set; }
        public String Identifier { get; set; }
        public List<CategoryValues> CategoryList { get; private set; }

        public Card(String p_identifier, String p_nameOfCard, List<CategoryValues> p_values)
        {
            Identifier = p_identifier;
            NameOfCard = p_nameOfCard;
            if (p_values == null)
                throw new ArgumentException();
            CategoryList = p_values;
        }
        public Card(String p_identifier, String p_nameOfCard)
        {
            Identifier = p_identifier;
            NameOfCard = p_nameOfCard;

        }


        public override string ToString()
        {
            return $" " + Identifier + "  " + NameOfCard;
        }

        public string IdentifierNameToString2()
        {
            return Identifier + " " + NameOfCard + " | " + string.Join(" | ", CategoryList);
        }
    }

}
