/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libro;

/**
 *
 * @author mwa
 */
public class alumno {
    
    private final int codigoEstudiante;
    private final float notaFinal;
    
    public alumno(String name, String surname, int age, int codigoEstudiante, float notaFinal) {
        super(name, surname, age);
        this.codigoEstudiante = codigoEstudiante;
        this.notaFinal = notaFinal;
        
    }
    
    public void mostrarDatos (){
        System.out.println("name: "+getName()+"\nsurname: " +getSurname() + "\nage: " +getAge()+ "\ncode student: "+ codigoEstudiante +"\nfinal note: "+ notaFinal);
    }
}
