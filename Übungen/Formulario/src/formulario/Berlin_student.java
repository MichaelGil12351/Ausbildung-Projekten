
package formulario;


public class Berlin_student extends Person{
private String schoolname;

    public Berlin_student(String name, String surname, int age, int schoolcode, float score, String schoolname) {
        super(name, surname, age, schoolcode, score);
        this.schoolname = schoolname;
    }
    
}
