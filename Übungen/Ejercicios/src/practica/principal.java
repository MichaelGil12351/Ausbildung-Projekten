/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica;

import java.util.ArrayList;
import java.util.List;


public class principal {
    
    
    public static void main(String args[])
    {
        List<persona> listaPersona = new ArrayList<>();
        
        List<String> nombres = new ArrayList<>();
        
        nombres.add("michael");
        nombres.add("Carlos");
        nombres.add("Jose");
        
        System.out.println("tamano es "+ nombres.size());
        
        System.out.println("el primer nombre es " + nombres.get(0)); 
        System.out.println("el tamano es: " +nombres.size());      
        
        
        for(String n : nombres){
            System.out.println("Nombres: "+n);
        }
        
        
    }
}
