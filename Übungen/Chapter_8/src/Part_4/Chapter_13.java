package Part_4;

import java.util.Scanner;

public class Chapter_13 {

    public static void main(String[] args) {
        test2();
}
    
    public static void test1 (){
        Scanner sc = new Scanner(System.in);
        String artikel;
        int price;
        int answer;
        System.out.println("Enter the articule");
        artikel = sc.nextLine();
        int versand;
        int express = 5;
        System.out.println("Enter the price");
        price = sc.nextInt();

        System.out.println("express shipping (Yes=0 or not=1)");
        answer = sc.nextInt();
        if (answer != 0) {
            express = 0;
        }

        if (price > 10) {
            versand = 3;

        } else {
            versand = 2;
        }
        int totalPrice = price + versand + express;
        System.out.println("Rechnung");
        System.out.println(artikel + ": " + price);
        System.out.println("Versand: " + (versand + express));
        System.out.println("Gesamt: " + totalPrice);
    

    }
    
     public static void test2 (){
         
}}