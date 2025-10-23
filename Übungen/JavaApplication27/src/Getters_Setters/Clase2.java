
package Getters_Setters;


public class Clase2 {
    private int edad;
    private final String apellido;
    private String nombre;
    private boolean esvip, esgay;
    public Clase2(int edad, String apellido, String nombre) {
        this.edad = edad;
        this.apellido = apellido;
        this.nombre = nombre;
        
       
    }

    public String getEdad() {                          //Captar o proporcionar la edad dime cual es la edad
        return "La edad del pana es "+edad;
    }

    public void setEdad(int edad) {                 //Definidores,  vamos a escribir la edad aqui peeee
        this.edad = edad;
    }

    public String getNombre() {
        return "El se llama " + nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

 
    }

 
    
    

