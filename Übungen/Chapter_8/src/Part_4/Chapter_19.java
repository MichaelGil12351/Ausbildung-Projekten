package Part_4;

import java.util.Random;
import java.util.Scanner;

public class Chapter_19 {

    public static void main(String[] args) {
        Exercise_32();
    }

    public static void start() {
        Double_Dado();
    }

    public static void Exercise_X() {
        double dollars = 1000.00;
        int year = 0;

        while (dollars < 1000000.00) {

            dollars = dollars + dollars * 0.05;

            dollars = dollars + 1000;

            year = year + 1;
        }

        System.out.println("It took " + year + " years to reach your goal.");
    }

    public static void Exercise_1() {
        Scanner sc = new Scanner(System.in);

        double dolarMonth;
        double dolarCurrent = 0;
        double win;
        double month = 1;
        String r = "y";

        while (r.equals("y")) {
            System.out.println("How many dollars do you earn per month?");
            dolarMonth = sc.nextDouble();

            System.out.println("How much money do you want to earn?");
            win = sc.nextDouble();

            while (dolarCurrent < win) {
                dolarCurrent = dolarCurrent + dolarMonth;
                month++;

            }

            System.out.println("You need " + month + " months to make: " + win + "\n");

            System.out.println("Continue? (y/n)");
            r = sc.next();
        }

    }

    public static void Dado_2() {

        Scanner scan = new Scanner(System.in);
        Random r = new Random();
        String y = "yes";
        while (y.equals("yes")) {
            System.out.println("You toss a " + (r.nextInt(6) + 1) + "\n");
            System.out.println("Continue? (yes/not)\"");
            y = scan.nextLine();

        }
    }

    public static void Double_Dado() {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        String y = "yes";
        while (y.equals("yes")) {
            System.out.println("You toss a: " + (r.nextInt(6) + 1 + r.nextInt(6) + 1));
            System.out.println("Continue? (yes/not)");
            y = sc.next();
        }
    }

    public static void Password() {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        int digits = 0;

        while (digits < 5) {
            System.out.println("Your password must have at least 5 characters.");
            System.out.print("How many characters do you want in your password? ");
            digits = scan.nextInt();
        }

        String choices = "abcdefghijklmnopqrstuvwxyz";
        choices = choices + choices.toUpperCase();
        choices = choices + "1234567890";

        String password = "";
        int j = 0;
        while (j < digits) {
            password = password + choices.charAt(rand.nextInt(choices.length()));
            j = j + 1;
        }

        System.out.println("Here is your password: " + password);
    }

    public static void Exercise_31() {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        int digitos = 1;

        while (digitos < 5) {
            System.out.println("Cuantos digitos quieres que sea tu contrasena?");
            System.out.println("tu contrasena debe tener mas de 5 digitos");
            digitos = sc.nextInt();
        }

        String letters = "abcdefghijklmnopqrstuvwxyz";
        letters = letters + letters.toUpperCase();
        letters = letters + "123456789";

        String password = "";
        int x = 0;
        while (x < digitos) {
            password = password + letters.charAt(rand.nextInt(letters.length()));
            x++;
        }
        System.out.println("Here is your password: " + password);
    }

    public static void Exercise_32() {

    }
}
