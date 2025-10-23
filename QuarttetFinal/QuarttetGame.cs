using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class QuarttetGame
	{
		public static IIOProvider SelectedIO { get; private set; }
		public Variant VariantChoice { get; private set; }

		public QuarttetGame(IIOProvider p_selectedIO)
		{
			if (p_selectedIO == null)
				throw new ArgumentNullException(nameof(p_selectedIO));
			SelectedIO = p_selectedIO;
		}
		


		public static void ChoiceQuarttet()
		{
			bool eingabeQuarttet = false;
			Console.WriteLine("Wilkommen to Quarttet, bitte wählen Sie ein Quarttet (0)TrumpfQuarttet or (1)ClassicQuarttet");
			int selectedQuarttet = int.Parse(Console.ReadLine());
			Quarttet quarttetGame = null;
			while (!eingabeQuarttet)
			{
				if (selectedQuarttet < 2 && selectedQuarttet > -1)
				{
					Variant variant = (Variant)selectedQuarttet;
					quarttetGame = CreateGame(variant, quarttetGame);
					eingabeQuarttet = true;
				}
				else
				{
					Console.WriteLine("Ungultige Eingabe, try again");
					eingabeQuarttet = false;
					selectedQuarttet = int.Parse(Console.ReadLine());
				}

			}
			IIOProvider console = new ConsoleIO(quarttetGame);
			quarttetGame.SelectedIO = console;
			quarttetGame.Play();
		}

		public static Quarttet CreateGame(Variant p_variant, Quarttet p_quarttet)
		{
			if (p_variant == Variant.Trumpf)
			{
				p_quarttet = new TrumpfQuarttet();

			}
			else if (p_variant == Variant.Classic)
			{
				p_quarttet = new ClassicQuarttet();

			}
			return p_quarttet;
		}
	}
}