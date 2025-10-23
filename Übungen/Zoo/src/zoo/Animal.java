package zoo;

public class Animal extends Living_Things {

    private String color;
    private String mortal;

    public String getColor() {
        return color;
    }

    public String getMortal() {
        return mortal;
    }

    public Animal(String color, String mortal, String name, int number, String DateofBirth) {
        super(name, number, DateofBirth);
        this.color = color;
        this.mortal = mortal;
    }

    @Override                                                                   //Sobre escritura de metodos
    public void showDetails() {
        System.out.println("The animal is named " + getName() + " is the animal mortal? " + getMortal() + " the color of the animal is " + getColor() + " the code of the animal is " + getNumber() + " The date of birth is " + getDateofBirth());
    }

    @Override
    public String toString() {
        String ret = "Name: " + getName();
        ret += "\nColor: " + getColor();
        ret += "\nIs mortal?: " + getMortal();
        ret += "\nThe number is: " + getNumber();
        ret += "\nThe date of Birth is:" + getDateofBirth();
        return ret;
    }

    @Override
    public void eat() {
        System.out.println("I like this food,I love to eat like as an animal");
    }

    public void sleep() {
        System.out.println("I'm sleeping, could you come later?");
    }

}
