package javaapplication20;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classnames always Uppercase (Persona, Alumno)
// variablenames always lowercase (name, age, height,...)
// Methodnames also always lowercase (mostrarDatos(), test(),...)
public class JavaApplication20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Alumno> alumnoList = new ArrayList<>();
        
        while(true){ //while true is a classical endless-loop

            System.out.println("Enter a firstname:");
            String firstname = sc.nextLine();

            System.out.println("Enter a lastname:");
            String lastname = sc.nextLine();

            System.out.println("Enter age:");
            int age = Integer.parseInt(sc.nextLine());

            System.out.println("Enter codigoEstudiante:");
            int codigoEstudiante = Integer.parseInt(sc.nextLine());

            System.out.println("Enter notaFinal:");
            float notaFinal = Float.parseFloat(sc.nextLine());

            //create a new alumno
            Alumno schuler = new Alumno(firstname, lastname, age, codigoEstudiante, notaFinal);
            //put this new alumno into the list
            alumnoList.add(schuler);
            
            boolean exitOuterLoop = false;
            System.out.println("Enter new Alumno?");
            while (true){
                String yesorno = sc.nextLine();
                if (yesorno.equalsIgnoreCase("no")){
                    exitOuterLoop = true;
                    break;
                }
                else if (yesorno.equalsIgnoreCase("yes")){
                    break;
                }
                else        
                    System.out.println("Please only enter YES or NO!");
            }
            
            if (exitOuterLoop)
                break;                
        }
        
        //iterate over all alumnos and print the infos
        for (Alumno schuler : alumnoList){ //for-each
            schuler.mostrarDatos();
        }
        System.out.println("------------------------------------------------------");
        for (int i=0;i<alumnoList.size();i++){
            alumnoList.get(i).mostrarDatos();
            System.out.println("finish");
        }

    }

}
