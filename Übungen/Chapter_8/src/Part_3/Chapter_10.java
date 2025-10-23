package Part_3;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Chapter_10 {

    public static void main(String args[]) {
        //test1();
        // test2();
        // test3();
        //  circle();
    }

    public static void test1() {

        Scanner sc = new Scanner(System.in);

        //Cents to Dollars
        // Declaration of variables.
        int dolar;
        int cent;
        int cresult;
        int dresult;
        // Get interactive user input
        System.out.println("Input the cent");
        cent = sc.nextInt();

        // Calculate the number
        cresult = cent / 100; // 650/100 = 6.5
        dolar = cresult % 100;

        // Output the result
        System.out.println("That is : " + dolar + "." + cresult);
    }

    private static void test2() {
        // Declaration of variables.
        int dollars;
        int cents;
        String inputNumberString;
        int inputNumber;
        int calculatedAnswer;

        // Get interactive user input
        inputNumberString = JOptionPane.showInputDialog("Enter Cents: ");

        // Convert String to int
        inputNumber = Integer.parseInt(inputNumberString);

        // Calculate the number
        dollars = inputNumber / 100;
        cents = inputNumber % 100;

        // Output the result
        System.out.println("The Cents entered equal: $" + dollars + "." + cents);
    }

    private static void test3() {
        int result1 = 650 / 100;
        double result2 = 650.0 / 100;

        System.out.println("RES1: " + result1);
        System.out.println("RES2: " + result2);
    }

    private static void circle() {
        //Area of a Circle

        int r = 3;
        double pi = Math.PI;
        double result = r * pi * r;
        System.out.println("The radius is : " + r + " The area is: " + result);

    }
}
