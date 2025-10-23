package Part_13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionPractice {

    public static void main(String[] args) {

        Divisionpractice();
    }

    public static void Divisionpractice() {
        Scanner scan = new Scanner(System.in);
        int num = 0;
        int div = 0;
        boolean goodData = false;

        do {

            try {

                System.out.print("Enter the numerator: ");
                num = scan.nextInt();

                System.out.print("Enter the divisor  : ");
                div = scan.nextInt();
                System.out.println(num + " / " + div + " is " + (num / div));
            } catch (InputMismatchException ex) {

                String flush = scan.next();
                char i = flush.charAt(0);
                if (i == 'q' || i == 'Q') {
                    goodData = true;
                } else {
                    System.out.println("You entered bad data.");
                    System.out.println("Please try again.");
                }

            } catch (ArithmeticException ex) {
                System.out.println("You can't divide " + num + " by " + div);

            }

        } while (!goodData);

    }
}
