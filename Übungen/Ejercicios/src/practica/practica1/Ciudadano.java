package practica.practica1;

import java.util.Scanner;

public class Ciudadano {

    String nombre;
   static  int edad;
    Scanner sc = new Scanner(System.in);

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {

        return nombre;
    }

    public static int getEdad() {
        return edad;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Ciudadano c1 = new Ciudadano();
        System.out.println("Introduce el name");
        c1.setNombre(sc.next());
        System.out.println("introduce los anos");
        c1.setEdad(sc.nextInt());
        
        
        if(getEdad()<= 18) {
            System.out.println("menor");
        }
        else{
            System.out.println("mayor");
        }
    }

}
