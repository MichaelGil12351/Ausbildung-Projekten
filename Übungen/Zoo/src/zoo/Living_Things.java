package zoo;

public class Living_Things {

    private String name;
    private int number;
    private String DateofBirth;

    public Living_Things(String name, int number, String DateofBirth) {
        this.name = name;
        this.number = number;
        this.DateofBirth = DateofBirth;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public String getDateofBirth() {
        return DateofBirth;
    }

    public void eat() {
        System.out.println("Yum Yum, I like eat so much! ");
    }

    public void eat(String meat) {                                               //Sobrecarga de metodos
        meat = "meat";
        System.out.println("Yum yum, i like to eat meat!");
    }

    public void showDetails() {
        System.out.println("");
    }
}
