package zoo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Zoo {

    private static Scanner sc;
    private static Scanner sc2;

    public static void main(String[] args) {
        Methoden.startScanner();
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        int userChoice;
        int exit=1;
        boolean again = true;

        do {

            try {
                userChoice = displayMenu(sc);

                switch (userChoice) {
                    case 1:
                        Methoden.methodeAnimal();
                        break;
                    case 2:
                        Methoden.methodeEmployee();
                        break;
                    case 3:
                        Methoden.methodeVisitant();
                        break;
                    case 4:
                        System.out.println("Thanks for cooming, I hope to see you the next time\n");
                        break;
                    default:
                        System.out.println("Enter a correct operation");

                }

            } catch (InputMismatchException e) {
                System.out.println("Please input an number: ");

            }
            try {
            System.out.println("Exit? (Yes 1 ||| Not 2)");
            exit = sc2.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Please input an number: ");
            }
            

        } while ( exit == 2);

    }

    public static int displayMenu(Scanner sc) {

        System.out.println("Welcome to the ebootis Zoo :) \n");
        System.out.println(" ->Make a selection<- ");
        System.out.println(" ---------------------------");
        System.out.printf("| 1) Animal       (Enter 1)|\n", "");
        System.out.printf("| 2) Employee     (Enter 2)|\n", "");
        System.out.printf("| 3) Visitant %3s (Enter 3)|\n", "");
        System.out.printf("| 4) Quit %7s (Enter 4)|\n", "");
        System.out.println(" ---------------------------\n");

       return sc.nextInt();

        

    }
    
    
    
}
