package Try_catch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExceptionThrower exceptionThrower = new ExceptionThrower();
        /*     try {                                                            //Versuch es zu machen und
            int n = sc.nextInt();
            System.out.println(n);
        } catch (InputMismatchException x) {                                    //Wenn es nicht funktioniert mach das, aber schreib mal den Fehlername und gibt ihn auch nen Name
            System.out.println("ingresa algo bien du clown");   */              // Vergiss nicht das, die erste und letzte Linie einer Fehlercode wichtig sind! und man brauch es um ein try catch zu verwenden

        try {
            exceptionThrower.divide();
        } catch (ArithmeticException x) {
            
            System.out.println(x.getMessage());                               // man kann auch verschidenen CATCHS schreiben, egal wie viele felhern es gibt
        }
        catch (InputMismatchException | IllegalArgumentException s) {
            
            if(s instanceof InputMismatchException)
            System.out.println("Falscher Eingabe");
            else
            System.out.println("Falscher Wert");
        }

    }
}
