package Part_5.Chapter_31;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double starTacho = sc.nextDouble();
        double endTacho = sc.nextDouble();
        double galls= sc.nextDouble();
        
        Auto auto = new Auto(starTacho, endTacho, galls);
        System.out.println("Meilen pro Gallonen: "+ auto.berechneMPG());
        System.out.println(auto.benzinschwein());
        System.out.println(auto.sparauto);
        
    }
}
