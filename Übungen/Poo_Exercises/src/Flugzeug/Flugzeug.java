
package Flugzeug;


public abstract class Flugzeug {
   private String hersteller;
   private int maxSpeed;
   private String immatNummer;
   private int anzahlFluegel=1;

    public Flugzeug(String hersteller, int maxSpeed, String immatNummer) {
        this.hersteller = hersteller;
        this.maxSpeed = maxSpeed;
        this.immatNummer = immatNummer;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public String getImmatNummer() {
        return immatNummer;
    }
   
   public boolean getLooping(){
       boolean getLooping= true;
       return getLooping;
   }
}
