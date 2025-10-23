using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace test
{
    public class QuarttetGame
    {
        //public static IIOProvider SelectedIO { get; private set; }
        public Variant VariantChoice { get; private set; }

        public QuarttetGame(IIOProvider p_selectedIO)
        {
            if (p_selectedIO == null)
                throw new ArgumentNullException(nameof(p_selectedIO));
            //SelectedIO = p_selectedIO;
        }
        public QuarttetGame()
        {

        }

        //private void InitQuartet()
        //{
 
        //    VariantChoice = SelectedIO.InputVariantChoice();
        //    DeckChoice = SelectedIO.InputDeckChoice();
        //    CurrentQuartet = QuartetFactory.CreateQuartet(DeckChoice, VariantChoice, SelectedIO);
        //}

        //public static void Run()
        //{
        //    do
        //    {
        //        IIOProvider selectedIO = new ConsoleIO(); /* */
        //        QuartetGame quartetGame = new QuartetGame(selectedIO); //hier IO uebergeben
        //        quartetGame.InitQuartet();
        //        selectedIO.QuartetInfo = CurrentQuartet; //IO uebergeben, welche QuartetInfo (erst nach Instanziierung moeglich)
        //        CurrentQuartet.StartGame();
        //    }
        //    while (SelectedIO.InputPlayAgain());
        //}

        public void ChoiceQuarttet()
        {
            bool eingabeQuarttet = false;
            Console.WriteLine("Wilkommen to Quarttet, bitte wählen Sie ein Quarttet (1)TrumpfQuarttet or (2)ClassicQuarttet");
            int selectedQuarttet = Int32.Parse(Console.ReadLine());
            while (!eingabeQuarttet)
            {
                if (selectedQuarttet == 1)
                {
                    TrumpfQuarttet trumpfVariant = new TrumpfQuarttet();
                    trumpfVariant.Play();
                    eingabeQuarttet = true;
                }
                else if (selectedQuarttet == 2)
                {
                    ClassicQuarttet classicVariant = new ClassicQuarttet();
                    classicVariant.Play();
                    eingabeQuarttet = true;
                }
                else
                {
                    Console.WriteLine("Ungultige Eingabe, try again");
                    eingabeQuarttet = false;
                    selectedQuarttet = Int32.Parse(Console.ReadLine());

                }
            }
        }
    }
}

