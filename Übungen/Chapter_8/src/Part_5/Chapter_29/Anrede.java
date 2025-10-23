package Part_5.Chapter_29;

import java.util.Scanner;

public class Anrede {

    public static void main(String[] args) {
        

        Scanner scan = new Scanner(System.in);
        String name = " ";

        while (!name.equals("")) 
         {
            System.out.println("Namen eingeben: ");
            name = scan.nextLine().trim();

            if (name.startsWith("Amy")|| name.startsWith("Buffy") || name.startsWith("Cathy")) 
            {
                System.out.println("Ms. " + name);
            } else if (name.startsWith("Elroy")|| name.startsWith("Fred") || name.startsWith("Graham")) 
            {
                System.out.println("Mr. " + name);
            } else       
                
                System.out.println(name);
            
         }
    }

}
