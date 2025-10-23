/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arraylists;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mwa
 */
public class ArrayLists {
    
    public static void main (String [] args) {
        
        
        List <Persona> personaList= new ArrayList<Persona> ();                                 //List <NombredelaClasse> newNombre = new ArrayList <NombredelaClasse> ();
        personaList.add(new Persona(152, "Michael", 24));                        
        personaList.add(new Persona(321, "Carlos", 22));
        personaList.add(new Persona(123, "jose", 19));
        personaList.add(new Persona(424, "Daniel", 25));                        //nombreDeLaLista.add(new Persona(Parametros))
        personaList.add(new Persona(222, "Reinel", 30));
        
        for (Persona fPersona: personaList) {   
            System.out.println("El nombre es: "+fPersona.getNombre()+" the age is: "+fPersona.getAge()+ " the number is: "+fPersona.getAge());
        }
        
    }
} 
