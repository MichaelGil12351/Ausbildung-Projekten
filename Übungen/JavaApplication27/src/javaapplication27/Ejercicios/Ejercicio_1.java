package javaapplication27.Ejercicios;

import java.util.Scanner;

public class Ejercicio_1 {

    public static void main(String[] args) {
        test2();
    }

    public static void test1() {

        Scanner sc = new Scanner(System.in);

        int age;
        System.out.println("Ingrese la edad de la persona");
        age = sc.nextInt();

        if (age < 18) {
            System.out.println("Es menor de edad");
        } else if (age == 18) {
            System.out.println("te falta un pelin");
        } else {
            System.out.println("Es mayor de edad");
        }
        System.out.println("enjoy the show");
    }

    public static void test2() {
        Scanner sc = new Scanner(System.in);
        double[] ventas = new double[4];

        for (int i = 0; i < ventas.length; i++) {
            System.out.println("venta n" + (i + 1));
            ventas[i] = sc.nextDouble();
        }

        int contador = 0;
        int total = 0;

        while (contador < ventas.length) {

            if (ventas[contador] > 20) {
                System.out.println(ventas[contador]);
                total++;
            }
            contador++;
        }
        System.out.println("El total de ventas mayores a 20 es: " + total);

    }

    public static void test3() {
        final double taxRate = 0.05;
        Scanner scan = new Scanner(System.in);
        double price;
        double tax;

        System.out.println("Enter the price:");
        price = scan.nextDouble();

        if (price >= 100.0) {
            tax = price * taxRate;
        } else {
            tax = 0.0;
        }

        System.out.println("Item cost: " + price + " Tax: " + tax + " Total: " + (price + tax));
    }

    public static void teste() {
        Scanner sc = new Scanner(System.in);
        int sales[] = new int[5];

        for (int i = 0; i < sales.length; i++) {
            System.out.println("Sale " + (i + 1));
            sales[i] = sc.nextInt();
        }

        int k = 0;
        int c = 0;
        
        for (int sale : sales)
        {
            if (sale > 200)
            {
                // Mach irgendwas mit S
                 System.out.println(sale);
                 c++;
            }
        }

        System.out.println("The number of sales greater than 200 are: " + c);

    }
}
