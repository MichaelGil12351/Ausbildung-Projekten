
package formulario;
import java.util.Scanner;


public class Formulario {

 
    public static void main(String[] args) {
        
        
        Scanner sc = new Scanner(System.in);
        Scanner scInt = new Scanner(System.in);
        System.out.println("How many azubis?");  
    int azubis = sc.nextInt();
        //why do we need  a cont?
    int cont [] = new int[azubis];
        
        for (int i = 0; i < cont.length; i++) {
            
        //no error when typing a letter instead of a number
        System.out.println("Enter the name of the azubi n. "+(i+1));      
        String name = sc.next();
        
        System.out.println("Enter the lastname of the azubi n. "+(i+1));
        String surname = sc.next();
        //andersrum
        System.out.println("Enter how old are the the azubi n. : "+(i+1));
        int age = sc.nextInt();
        boolean bool = false;

         while (age != 1)
        {
            try
            {
                Scanner input = new Scanner(System.in);
                age = input.nextInt();
                bool = true;
            }
            catch (Exception e)
            {
                System.out.println("Die Eingabe war ungültig. Bitte nochmal versuchen.");
            }
        }

        System.out.println("Enter the schoolnumber of the azubi n.  "+(i+1));
        int schoolcode = sc.nextInt();
        
        System.out.println("Enter the finish score of the azubi n. "+(i+1));
        float score = sc.nextFloat();
        
       
     
       Person n = new Person ( name, surname, age, schoolcode, score);
       
       }
        //How can I save the information and then read it?
        System.out.println("finish");
    }

}
