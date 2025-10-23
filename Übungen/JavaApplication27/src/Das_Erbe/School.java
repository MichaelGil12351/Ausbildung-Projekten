package Das_Erbe;

import java.util.Scanner;

public class School {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
       
        Person n1 = new Person("Michael","Wagner",5);
        Student estudiante= new Student(2, 525, "Michael", "Wagner", 25);
        Teacher teacher= new Teacher(525, "Roberto", "Gonzales", 36);
        
        System.out.println("Student");
        estudiante.mostrarDatos();
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Teacher");
        teacher.mostrarDatos();
    }
}
