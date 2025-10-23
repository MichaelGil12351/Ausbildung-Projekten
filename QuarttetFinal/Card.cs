using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class Card
	{
		public string NameOfCard { get; set; }
		public string Identifier { get; set; }
		public List<CategoryValues> CategoryList { get; private set; }

		public Card(string p_identifier, string p_nameOfCard, List<CategoryValues> p_values)
		{
			Identifier = p_identifier;
			NameOfCard = p_nameOfCard;
			if (p_values == null)
				throw new ArgumentException();
			CategoryList = p_values;
		}
		public Card(string p_identifier, string p_nameOfCard)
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
