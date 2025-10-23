package Array_1.discoDuro;

import java.util.Scanner;

public class Disco_duro {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la longitud");
        int longitud = sc.nextInt();
        int num = 0;
        int array[] = new int[longitud];
        for (int i = 0; i < longitud; i++) {
            System.out.print((i + 1) + ")Enter the number of the array (only numbers from 1 to 10): ");
            
            do {
                num = sc.nextInt();
                if (!(num < 10 && num > 0)) {
                    System.out.println("Falscher wert, versuch es nochmal (1-10)");
                    System.out.print((i + 1) + ")Enter the number of the array: ");
                }

                array[i] = num;
            } while (!(num < 10 && num > 0));
        }

        for (int farray : array) {
            
            System.out.println("The array is[" + farray + "]");
            
            
        }

    }

}
