package taschenRechner;

import java.util.Scanner;

public class ZooRechner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int userChoice;

        do {
            userChoice = displayMenu(sc);

            switch (userChoice) {
                case 1:
                    System.out.println("Animal");
                    break;
                case 2:
                    System.out.println("Employee");
                    break;
                case 3:
                    System.out.println("Visitant");
                    break;
                case 4:
                    System.out.println("Thanks for cooming, see you the next time! ");
                    break;
                default:
                    System.out.println("Enter a correct operation");

            }
        } while (userChoice != 4);

    }








public static int displayMenu(Scanner sc) {

        System.out.println("Welcome to the ebootis Zoo :) \n");
        System.out.println("Enter the living things you wish to enter");
        System.out.println(" ->Make a selection<- ");
        System.out.println(" ---------------------------");
        System.out.printf("| 1) Animal       (Enter 1)|\n", "");
        System.out.printf("| 2) Employee     (Enter 2)|\n", "");
        System.out.printf("| 3) Visitant %3s (Enter 3)|\n", "");
        System.out.printf("| 4) Quit %7s (Enter 4)|\n", "");
        System.out.println(" ---------------------------");

        return sc.nextInt();

    }
}
