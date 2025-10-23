package Part_4;

import java.util.Scanner;

public class Chapter_12 {

    public static void main(String args[]) {
        test();
    }

    public static void exercise1() {
        Scanner sc = new Scanner(System.in);

        int price;
        int tax = 10;

        System.out.println("Enter the price of the object");
        price = sc.nextInt();
        int discount = price / tax;
        if (price > 1900) {
            System.out.println("You got a discount, the price is now: " + (price - discount));
        } else {
            System.out.println("you dont got a discount the price ist the same: " + price);
        }
    }

    public static void exercise2() {
        int schraube = 5;
        int mutter = 3;
        int unterlegscheibe = 1;
        int result = (schraube * 12) + (mutter * 8) + (unterlegscheibe * 24);

        System.out.println("numbers of bolts: 12");
        System.out.println("numbers of nuts: 8");
        System.out.println("numbers of washers: 24");
        System.out.println("");
        System.out.println("Total cost: " + result);
    }

    public static void exercise3() {
        Scanner sc = new Scanner(System.in);
        int gj;

        int aj;

        System.out.println("geburstjahr?");
        gj = sc.nextInt();
        System.out.println("aktualles Jahr");
        aj = sc.nextInt();
        int age = (aj - gj);

        System.out.println("Ihr alter is: " + age);
    }

    public static void exercise4() {
        Scanner sc = new Scanner(System.in);

        int look, smell, hunger;

        System.out.println("how hungry do u are (1-10)?");
        hunger = sc.nextInt();

        System.out.println("How nice do the cookies look? (1-10)");
        look = sc.nextInt();

        System.out.println("How nice do the cookies smell? (1-10) ");
        smell = sc.nextInt();

        if ((look + smell + hunger) > 15) {
            System.out.println("buy this shit cookie");
        } 
        else {
            System.out.println("dont buy");
        } 
        System.out.println("Continue down the Mall");
    }
    
    
    public static void test () {
   
         Scanner sc = new Scanner(System.in);
         int preise=4500;
        int cash;
        
        System.out.println("how many cash do u have");
        cash = sc.nextInt();
        
        if (cash<preise) {
            System.out.println("u dont can buy, u need "+(preise-cash)+" to buy ");
        }
    }
}
