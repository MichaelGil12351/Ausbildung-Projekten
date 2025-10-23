
package Überladung;


public class Metodos {
    String nombre;
    int edad;
    int dni;

    public Metodos(int dni) {
        this.dni = dni;
    }
    public Metodos(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public void correr(){
        System.out.println("Me llamo "+ nombre +" tengo la edad de "+ edad+ " y estoy corriendo pq me gusta");
    }
    
    public void correr(int km){
        System.out.println("he corrido "+ km + " kilometros y estoy mamado");
    }
    
}
