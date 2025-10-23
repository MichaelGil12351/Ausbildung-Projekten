package Exercise_3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double lado, base;
        int numeroT;

        System.out.println("Cuantos triangulos hay?: ");
        numeroT = sc.nextInt();

        Triangulo_Isosceles triangulo[] = new Triangulo_Isosceles[numeroT];
        
        for (int i = 0; i < triangulo.length; i++) {
            
            System.out.println("Introduzca las caracteristicas del Triangulo n. "+(i+1));
            System.out.print("Introduzca el lado del Triangulo: ");
            lado = sc.nextDouble();
            System.out.print("Introduzca la base del Triangulo: ");
            base = sc.nextDouble();
            
            triangulo[i] = new Triangulo_Isosceles(base,lado);
            
            
         
            
            
            System.out.println("El area del triangulo n." +(i+1)+ " es: "+ triangulo[i].obtenerArea());
            System.out.println("El perimetro del triangulo n." +(i+1)+ " es: "+ triangulo[i].obtenerPerimetro());
        }

    }

}
