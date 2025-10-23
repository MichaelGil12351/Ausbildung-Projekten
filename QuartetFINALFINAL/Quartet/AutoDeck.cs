using System;
using System.Collections.Generic;
using System.Linq;

namespace QuartetBackend
{
	public class AutoDeck : Deck
	{
		private readonly List<string> m_valueOfCards = new List<string> { "A", "B", "C", "D", "E", "F", "G", "H" };
		public List<string> ValueOfCard { get { return m_valueOfCards; } set { } }
		private List<string> m_nameAutos = new List<string>() { "Ferrari", "Porsche", "Audi", "Ford", "BMW", "Volkswagen", "Chevrolet", "Volvo" };
		public List<int> maxSpeed = new List<int>(new int[] { 80, 90, 130, 240, 250, 260, 270, 280, 290 });
		public List<int> engineCapacity = new List<int>(new int[] { 10, 20, 30, 40, 50, 60, 70, 80, 90 });
		public List<int> power = new List<int>(new int[] { 70, 80, 90, 100, 110, 120, 130, 140 });
		public List<int> durability = new List<int>(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 });
		private Random m_random = new Random();



		public override void InitDeck()
		{
			for (int i = 0; i < 8; i++)
			{
				for (int j = 1; j < 5; j++)
				{
					string identifier = m_valueOfCards.ElementAt(i) + j;
					CardsOfDeck.Add(new Card(identifier, m_nameAutos.ElementAt(m_random.Next(8))));
				}
			}
		}
		public List<CategoryValues> ValuesListOfCards()
		{
			List<CategoryValues> valuesList = new List<CategoryValues>();   //Se puede usar el code en otro, cuando se hace con una foreach para ampliar la forma en que se pueda pegar el codigo.. pero no es necesario como tal
			valuesList.Add(new CategoryValues("SPEED", GetRandomValueFromList(maxSpeed), true));
			valuesList.Add(new CategoryValues("PS", GetRandomValueFromList(engineCapacity), true));
			valuesList.Add(new CategoryValues("POWER", GetRandomValueFromList(power), true));
			valuesList.Add(new CategoryValues("STRONG", GetRandomValueFromList(durability), true));
			return valuesList;
		}
		public void InitDeckTrumpf()
		{
			for (int i = 0; i < 8; i++)
			{
				for (int j = 1; j < 5; j++)
				{
					string identifier = m_valueOfCards.ElementAt(i) + j;
					CardsOfDeck.Add(new Card(identifier, m_nameAutos[j], ValuesListOfCards()));
				}
			}
		}

		public int GetRandomValueFromList(List<int> p_value)
		{
			Random random = new Random();
			int randomNumber = random.Next(0, p_value.Count);
			int randomNumberOfList = p_value[randomNumber];
			return randomNumberOfList;
		}

		public int GetSizeOfDeck() => CardsOfDeck.Count;

		//public List<string> GetValueOfCard()
		//{
		//	return ValueOfCard;
		//}
	}
}
