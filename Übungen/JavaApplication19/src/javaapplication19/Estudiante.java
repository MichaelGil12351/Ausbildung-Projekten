/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication19;


public class Estudiante extends Persona {
  private int codigoEstudiante;
  private double notaFinal;

    public Estudiante(String nombre, String apellido, int age, int codigoEstudiante, float notaFinal) {
       super (nombre, apellido,age);
       this.codigoEstudiante = codigoEstudiante;
       this.notaFinal = notaFinal;  
    }
  
   public void mostrarDatos () {
       System.out.println("Nombre: "+ getNombre()+" \napellido: "+getApellido()+" \nedad: "+getAge()+" \ncodigo de escuela: "+codigoEstudiante+" \ncon una nota de: "+notaFinal);
   }
    
  
  
    
}
