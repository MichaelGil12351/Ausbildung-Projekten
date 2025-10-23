//
package zoo;

public class Employee extends Living_Things {

    private int ExpYears;
    private int FamilyMembers;

    public int getExpYears() {
        return ExpYears;
    }

    public int getFamilyMembers() {
        return FamilyMembers;
    }

    public Employee(String name, int number, String DateofBirth, int ExpYears, int FamilyMembers) {
        super(name, number, DateofBirth);
        this.ExpYears = ExpYears;
        this.FamilyMembers = FamilyMembers;
    }

    public void walk() {
        System.out.println("I'm Walking!");
    }

    public void work() {
        System.out.println("I work a lot and I don't rest, I need a vacation jeje");
    }

    @Override
    public void eat() {
        System.out.println("I like to eat in the company");
    }

    @Override
    public void showDetails() {
        System.out.println("The name is " + getName() + " ,the code of employee is: " + getNumber() + " ,the date of Birth is " + getDateofBirth() + " ,the years of Experiencs are " + getExpYears() + " ,the number of family members are " + getFamilyMembers());
    }
}
