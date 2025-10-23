package Exercise_1;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cuadrilatero c1;
        float lado1, lado2;
        System.out.println("n1");
        lado1 = sc.nextFloat();
        System.out.println("n2");
        lado2 = sc.nextFloat();

        if (lado1 == lado2) {
            c1 = new Cuadrilatero(lado1);
            System.out.println("Es un cuadrado");
        } else {
            c1 = new Cuadrilatero(lado1, lado2);
            System.out.println("Es un cuadrilatero");
        }

        System.out.println("El perimetro es: " + c1.getPermietro());
        System.out.println("El area es: " + c1.getArea());
    }
}
