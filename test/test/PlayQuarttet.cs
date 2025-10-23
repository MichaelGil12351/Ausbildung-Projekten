
using System;
using test;

public class PlayQuarttet
{
    private static void Main(string[] args)
    {
        QuarttetGame newQuarttet = new QuarttetGame();
        
        ChoiceQuarttet();

    }

    public static void ChoiceQuarttet()
    {
        bool eingabeQuarttet = false;
        Console.WriteLine("Wilkommen to Quarttet, bitte wählen Sie ein Quarttet (1)TrumpfQuarttet or (2)ClassicQuarttet");
        int selectedQuarttet = Int32.Parse(Console.ReadLine());
        while (!eingabeQuarttet)
        {
            if (selectedQuarttet == 1)
            {
                TrumpfQuarttet trumpfVariant = new TrumpfQuarttet();
                ConsoleIO console = new ConsoleIO(trumpfVariant); 
                trumpfVariant.SelectedIO= console;
                trumpfVariant.Play();
                eingabeQuarttet = true;
            }
            else if (selectedQuarttet == 2)
            {
                ClassicQuarttet classicVariant = new ClassicQuarttet();
                ConsoleIO console = new ConsoleIO(classicVariant);
                classicVariant.SelectedIO = console;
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