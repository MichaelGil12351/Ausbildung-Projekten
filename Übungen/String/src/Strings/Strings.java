/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Strings;

/**
 *
 * @author mwa
 */
public class Strings {

    //Metodos del String
    public static void main(String[] args) {

        String name = "Michael";
        int lastLetter;

        lastLetter = name.length();

        System.out.println(name.length());

        System.out.println(name.charAt(2));

        System.out.println("The last letter is " + name.charAt(lastLetter - 1));

        String frase = "Hoy es un excelente dia para aprender a programar en Java";
        String frase_substring = "Hola, me llamo michael y " + frase.substring(0, 29) + "tener motivacion";

        System.out.println(frase_substring);

        //equals and equeaslIgnoreCase
        String alumno1, alumno2;

        alumno1 = "David";
        alumno2 = "david";

        System.out.println(alumno1.equals(alumno2));

        String alumno3, alumno4;
        alumno3 = "Michael";
        alumno4 = "michael";

        System.out.println(alumno3.equalsIgnoreCase(alumno4));

    }

}
