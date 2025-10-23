/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication19;

/**
 *
 * @author mwa
 */
public class Persona {
    
    private String nombre;
    private String apellido;
    private int age;

    public Persona(String nombre, String apellido, int age) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.age = age;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getAge() {
        return age;
    }
    
    
}
