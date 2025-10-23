
package Dateien;

import java.util.Scanner;

public class Dateien {
    Scanner sc = new Scanner(System.in);
    String name=sc.next();
    int anzahl=name.length();
    int n;

   
    
    public Dateien(String name, int zahl, int n) 
     {
        this.name = name;
        this.anzahl = zahl;
        this.n = n;
     }

    @Override
    public String toString() {
        return "Dateien{" + "sc=" + sc + ", name=" + name + ", anzahl=" + anzahl + ", n=" + n + '}';
    }

    public String getName()
     {
        return name;
     }

    public int getAnzahl()
     {
        return anzahl;
     }

 
    
    public void showDetails() 
     {
        System.out.println("Die Datei " +getName()+" enthält "+getAnzahl()+" Zeilen, die länger als "+anzahl+ " Zeichen sind");
     }
}
