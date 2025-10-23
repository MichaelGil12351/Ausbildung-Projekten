
package Das_Erbe;

public class Student extends Person{
    
    float noteFinal;
    int nStudent;

    public Student(float noteFinal, int nStudent, String name, String apellido, int edad) {
        super(name, apellido, edad);
        this.noteFinal = noteFinal;
        this.nStudent = nStudent;
    }
    
    
    
    @Override
   public void mostrarDatos(){
       System.out.println("the student is: "+getName()+"\nlastname: "+getApellido()+"\nthe age is: "+getEdad()+"\nthe note is: "+noteFinal+"\nthe number of student is: "+nStudent);
   }
    
}
