
import java.util.Scanner;


public class Ejercicio_10 {

  
    public static void main(String[] args) {
   Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese el primer numero");
        int num1=sc.nextInt();
        System.out.println("Ingrese el segundo numero");
        int num2=sc.nextInt();
        System.out.println("Que operacion quiere realizar '+,-,*,/'");
        char operador=sc.next().charAt(0);
      
        switch (operador){
            
            case '/' ->     System.out.println(num1 / num2);
            case '*' ->     System.out.println(num1 * num2);
            case '+' ->     System.out.println(num1+ num2);
            case '-' ->     System.out.println(num1- num2);
            default -> System.out.println("k ase pirobo");
        }
        
}
}