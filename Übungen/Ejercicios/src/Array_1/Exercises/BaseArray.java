package Array_1.Exercises;

import java.util.Scanner;

public class BaseArray {

    public static void main(String[] args) {
        s3();
    }

    public static void s1() {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[5];

        for (int i = 0; i < n.length; i++) {
            System.out.print((i + 1.) + " Introduce the number: ");

            n[i] = sc.nextInt();
        }

        for (int for_n : n) {
            System.out.println("number: " + for_n);
        }
    }

    public static void s2() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantos numeros?");
        int nElementos = sc.nextInt();
        int[] num = new int[nElementos];
        int[] num2 = {5, 2, 3, 4};

        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);

        }

    }

    public static void s3() {
       
        Scanner sc = new Scanner(System.in);
        
        
        
        System.out.println("q tamano??");                                     //Hacer un contadorrrr
        int nElementos = sc.nextInt();
        String[] letras = new String[nElementos];
        
        for (int i = 0; i < letras.length; i++) {                               //Hacer una for schleife donde se guardaran en el array los datos
            System.out.println((i+1)+" Letra: ");
            letras[i] = sc.next();
        }
        System.out.println("el resultado es: ");                              //Imprimir los datos del array!
        
        for (String for_letras:letras){                                         //for each
            System.out.println(for_letras);
        }
    }
}
