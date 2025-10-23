
package formulario;


public class Person {
    private String name;
    private String surname;
    private int age;
    private int schoolcode;
    private float score;

    public Person(String name, String surname, int age, int schoolcode, float score) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.schoolcode = schoolcode;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public int getSchoolcode() {
        return schoolcode;
    }

    public float getScore() {
        return score;
    }
    public void showDates (){
        System.out.println("There are the azubis.");
        System.out.println(getName()+getSurname()+ getAge()+ getSchoolcode() + getScore());
    }
}
