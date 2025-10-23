package taschenRechner;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int userChoice;

        double firstNumber=0;
        double secondNumber=0;                                                  //SEGUNDO PASO, Declara las variables con las que vas a empezar a trabajar, crea otro variable para el userChoice        
                                                                                //La decision del usuario sera igual a el display y dentro del display estara el Scanner de parametro ya que con ese
                                                                                //vamos a leer el resultado
                                                                                
          System.out.println("Hola carolina jeje");                                                                      
                                                                                
       do {                                                                     //CUARTO PASO.Al hacer el do while, permitimos que se repita tantas veces hasta que queramos salir del programa con el switch
            
           try {
                System.out.print("Enter first number: ");
                firstNumber = sc.nextDouble();
                System.out.print("Enter second number: ");
                secondNumber = sc.nextDouble();
            }
            
            catch (InputMismatchException ime){
                    System.out.println("Invalid format");
                    }
            
            
            
            
            userChoice = displayMenu(sc);

            switch (userChoice) {                                               //TERCER PASO, creamos el switch de la variable userChoice, declaramos los diversos casos y creamos despues los metodos de cada caso
               
                case 1:
                    System.out.println("Result of addition is: " + add(firstNumber, secondNumber));
                    break;
                case 2:
                    System.out.println("Result of subtraction is: " + subtraction(firstNumber, secondNumber));
                    break;
                case 3:
                    System.out.println("Result of multiplication is: " + multiplication(firstNumber, secondNumber));
                    break;
                case 4:
                    if (secondNumber == 0)
                    {
                        System.out.println("the operation cant divide by zero");
                    }
                    else {
                       System.out.println("Result of division is: " + division(firstNumber, secondNumber));
                    }
                    
                    break;
                case 5:
                    System.out.println("Result of expotentiation is: " + exp(firstNumber, secondNumber));
                    break;
                case 6:
                    System.out.println("See you the next time :), bye! ");
                    break;

                default:                                                        //Podriamos o deberiamos crear un default en caso de que este un ungultigerEingabe 
                    System.out.println("Enter a correct operation");

            }
        } while (userChoice != 6);

    }

    public static int displayMenu(Scanner sc) {                                 //PRIMER PASO: Crear el display con retorno, con un static e INT para poder retornarlo

        System.out.println(" Make a selection ");
        System.out.println(" ----------------");
        System.out.printf("| 1) + %10s|\n", "");                      //Para hacer esto necesitamos cambiar el print y ponerlo con f
        System.out.printf("| 2) - %10s|\n", "");                      //
        System.out.printf("| 3) * %10s|\n", "");
        System.out.printf("| 4) / %10s|\n", "");
        System.out.printf("| 5) ^ %10s|\n", "");
        System.out.printf("| 6) Quit %7s|\n", "");
        System.out.println(" ----------------");

        return sc.nextInt();

    }

    public static double add(double firstNumber, double secondNumber) {          // Crea los metodos , public static DOUBLE ya que trabajamos con doubles y en el return, lo que queremos obtener dependiendo del caso

        return firstNumber + secondNumber;
    }

    public static double exp(double firstNumber, double secondNumber) {

        return (firstNumber * secondNumber) * 2;
    }

    public static double subtraction(double firstNumber, double secondNumber) {

        return firstNumber - secondNumber;
    }

    public static double multiplication(double firstNumber, double secondNumber) {

        return firstNumber * secondNumber;
    }

    public static double division(double firstNumber, double secondNumber) {
      
            return firstNumber / secondNumber;            
    }
    
    
    
    
    
}
