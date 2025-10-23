package Part_5.Chapter_26;

import java.util.Scanner;

public class equals {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Integer num[] = new Integer[5];
        int sum = 0;

        System.out.println("Do you want to enter an Numbers? <ja> oder <nein>");
        String chooise = sc.next();

        if (chooise.equals("ja")) {

            for (int i = 0; i < num.length; i++) {
                System.out.println("Geben Sie " + (i + 1) + " Zahl ein");
                num[i] = sc.nextInt();
                sum += num[i];

            }
            System.out.println("Gesamtsume: " + sum);

        }
        else 
            System.out.println("Okey, bye! ");
    }

}
