package Part_5.Chapter_31;

public class Auto {

    // Instanzvariablen
    double startMeilen;   // Anfangsstand Tachometer
    double endMeilen;     // Endstand Tachometer
    double gallonen;      // verbrauchte Gallonen Benzin
    boolean benzinschwein;
    boolean sparauto;

    // Konstruktor
    Auto(double startTacho, double endTacho, double galls) {
        startMeilen = startTacho;
        endMeilen = endTacho;
        gallonen = galls;
    }

    // Methoden
    public double berechneMPG() {
        return (endMeilen - startMeilen) / gallonen;
    }

    public boolean benzinschwein() {
        if (berechneMPG() > 15) {

            
            return benzinschwein;
        } else {
            return false;
        }

    }
    
    public boolean sparauto(){
        if(berechneMPG() >20) {
            System.out.println("Sparauto");
            return true;
           
        }else {
            return false;
        }
    }
}
