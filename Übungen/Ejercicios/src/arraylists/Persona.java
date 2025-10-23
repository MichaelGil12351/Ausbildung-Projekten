
package arraylists;


public class Persona {
    
    int num;
    String nombre;
    int age;

    public Persona(int num, String nombre, int age) {
        this.num = num;
        this.nombre = nombre;
        this.age = age;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
