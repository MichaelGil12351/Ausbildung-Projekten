package Part_4;

import java.util.Scanner;

public class Chapter_15 {

    public static void main(String[] Args) {
        Exercise_3();
    }

    private static void Exercise_1() {
        for (int i = 5; i < 10; i++) {
            System.out.println(i);
        }
    }

    private static void Exercise_2() {
        String h = "Hello";
        for (int i = 0; i < 6; i++) {
            System.out.println(h);
        }

    }

    private static void Exercise_3() {
        Scanner sc = new Scanner(System.in);
        String fWord, sWord;

        System.out.println("Enter first word: ");
        fWord = sc.next();
        System.out.println("Enter second word: ");
        sWord = sc.next();

        System.out.println(fWord + "..............." + sWord);
    }

    
}
