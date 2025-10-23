package Part_3;

import java.util.Scanner;

public class Chapter_9 {

    public static void main(String[] args) {
        exercise1();
        exercise2();
        exercise3();
    }

    public static void exercise1() {

        Scanner sc = new Scanner(System.in);
        System.out.println("How many hours did u worked?");
        long hoursWorked = sc.nextInt();
        double payRate = 15.0, taxRate = 0.15;
        System.out.println("HoursWorked: " + hoursWorked);
        System.out.println("Pay Amount: " + (hoursWorked * payRate));
        System.out.println("tax Amount: " + (hoursWorked * payRate * taxRate));
    }

    public static void exercise2() {
        System.out.println("Exercise 2 --------------");
        int x = 4;
        System.out.println("3x²-8x+4");
        System.out.print("if x is: " + x + " the resultat is: ");
        System.out.println((3 * x * x) - (8 * x) + 4);
    }

    public static void exercise3() {
        System.out.println("Exercise 3---------");

        int April = 12;
        int May = 14;
        int June = 8;
        double rainfall = 11.333333;

        System.out.println("Abril: " + (April * rainfall));
    }
}
