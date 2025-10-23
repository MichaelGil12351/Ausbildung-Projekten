package Loops_Java;

import java.util.InputMismatchException;
import java.util.Scanner;

public class maxMin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        

        try {
            int num;
        System.out.println("Introduce a number: ");
        num = sc.nextInt();
        int max = num;
        int min = num;
            if (num >= 0) {
                while (true) {
                    System.out.println("Introduce a number: ");
                    num = sc.nextInt();

                    if (num < 0) {
                        break;
                    }
                    if (num > max) {
                        max = num;
                    }
                    if (num < min) {
                        min = num;
                    }
                }
                System.out.println("Minimum is: " + min + "\n Maximal is: " + max);

            }
            System.out.println("Your number is not correct. ");
        } catch (InputMismatchException s) {
            System.out.println("introduce other number: ");
            
        }
        
    }
}
