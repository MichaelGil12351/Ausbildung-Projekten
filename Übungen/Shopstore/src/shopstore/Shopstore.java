
package shopstore;
import java.util.Scanner;

public class Shopstore {

   
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Wie heißt du?");
        String name = sc.next();
        System.out.println("Wie alt bist du?");
        int age = sc.nextInt();
            
        String introduction = "Mein name ist " + name + " und ich bin " + age + " alt.";
        System.out.println(introduction);
    }
    
}
