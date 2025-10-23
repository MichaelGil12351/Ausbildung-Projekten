
public class Auto {

    private String name;
    private String nachname;
    private String hobbys;
    private int Alter ;
    private int libliengsnummer;
    private int speed;
     public Auto (String name, String nachname, String hobbys, int Alter, int libliengsnummer, int speed) {
         this.name=name;
         this.nachname=nachname;
         this.hobbys=hobbys;
         this.Alter=Alter;
         this.libliengsnummer=libliengsnummer;
          this.speed=speed;
     }     

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
  
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNachname() {
        return nachname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public String getHobbys() {
        return hobbys;
    }

    public void setHobbys(String hobbys) {
        this.hobbys = hobbys;
    }

    public int getAlter() {
        return Alter;
    }

    public void setAlter(int Alter) {
        this.Alter = Alter;
    }

    public int getLibliengsnummer() {
        return libliengsnummer; 
    }

    public void setLibliengsnummer(int libliengsnummer) {
        this.libliengsnummer = libliengsnummer;
    }
 public String toString(){
        return ("El codigo que muestra se llama "+name+""+" en una velocidad de " +speed+" kmh");
    }
}
