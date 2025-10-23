
package Das_Erbe;


public class Person {
    private String name;
    private String apellido;
    private int edad;

    public Person(String name, String apellido, int edad) {
        this.name = name;
        this.apellido = apellido;
        this.edad = edad;
    }
    
    public String getName(){
        return name;
    }

    public String getApellido() {
        return apellido;
    }
    public int getEdad() {
        return edad;
    }
    
    public void mostrarDatos(){
        System.out.println("holis");
    }
    
}
