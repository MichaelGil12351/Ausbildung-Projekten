package janExercisees;

import java.util.Scanner;

public class Obst {

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        
        String[] vegetables = {"cabbage", "dates"};
        String[] fruits = {"Apfel", "Birne"};
        int preis = 0;
        int kilo = 0;
        int amount = 0;
        boolean buy = true;
        String userSelection = "";
        
        while (buy == true) 
        {
            System.out.println("Fruit or Vegetable");
            userSelection = sc.next();
            if (userSelection.equalsIgnoreCase("Fruit"))
            {
                System.out.println("Which fruit?");
                switch (sc.next()) {
                    case "apple":
                        preis = 3;
                        break;
                    case "pear":
                        preis = 2;
                        break;
                }

                System.out.println("How many??");
                amount = sc.nextInt();

                System.out.println("The price is " + preis * amount + "$");
                System.out.println("Do you wish to continue shopping? Yes or not ");
                userSelection = sc.next();
                if (userSelection.equalsIgnoreCase("Yes"))
                {
                    buy = true;
                } else {
                    buy = false;
                }

            } else if (userSelection.equalsIgnoreCase("Vegetable")) 
            {
                System.out.println("Which Vegetable?");
                switch (sc.next()) {

                    case "cabbage":
                        preis = 2;
                        break;
                    case "dates":
                        preis = 4;
                        break;
                }
                System.out.println("Enter the quantity in kilos");
                kilo = sc.nextInt();

                System.out.println("The price is " + preis * kilo);
                System.out.println("Do you wish to continue shopping? Yes or not ");
                userSelection = sc.next();
                if (userSelection.equalsIgnoreCase("Yes"))
                {
                    buy = true;
                } else {
                    buy = false;
                }
            }

        }
        System.out.println("Thanks for shooping! cya");
    }
}
