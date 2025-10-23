package zoo;

public class Visitant extends Living_Things {

    private String socio;

    public Visitant(String name, int number, String DateofBirth, String socio) {
        super(name, number, DateofBirth);
        this.socio = socio;
    }

    public String getSocio() {
        return socio;
    }

    public void ask() {
        System.out.println("Hi,where are the bathrooms? do you maybe know?");
    }

    public void review() {
        System.out.println("Today was a great day, I liked it a lot, we hope to come the next year! see you soon.");
    }

    @Override
    public void showDetails() {
        System.out.println("The name is: " + getName() + "\nThe code is: " + getNumber() + "\nThe date of birthis: " + getDateofBirth() + "\nSocio?: " + getSocio());
        System.out.println("----------------------------------------------------------------");
    }
}
