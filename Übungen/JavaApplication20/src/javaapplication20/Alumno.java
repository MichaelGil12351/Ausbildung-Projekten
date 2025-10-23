
package javaapplication20;


public class Alumno extends Persona{

    private final int codigoEstudiante;
    private final float notaFinal;
    
    public Alumno(String name, String surname, int age, int codigoEstudiante, float notaFinal) {
        super(name, surname, age);
        this.codigoEstudiante = codigoEstudiante;
        this.notaFinal = notaFinal;
        
    }
    
    public void mostrarDatos (){
        System.out.println("name: "+getName()+"\nsurname: " +getSurname() + "\nage: " +getAge()+ "\ncode student: "+ codigoEstudiante +"\nfinal note: "+ notaFinal);
    }
}
