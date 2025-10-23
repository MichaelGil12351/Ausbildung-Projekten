
package Das_Erbe;


public class Teacher extends Person {                                            // con la palabra extends mas el nombre de la clase, indicamos que es la hija menor y heredara los atributos
    
    
    private int nTeacher;                                                       //agregamos los atributos nuevos de cada subClase

    public Teacher(int nTeacher, String name, String apellido, int edad) {
        super(name, apellido, edad);                                            //super indica que ya estan inicializados y entre parentesis escribis los NOMBRES de las variables inicializadas)
        this.nTeacher = nTeacher;                                               // Declaran las variables aun no inicializadas
    }
    
   
    @Override                                                                   //Sobre escritura de metodos, con esto indicamos que queremos ESTE metodo y no el de la clase PRINCIPAL, sin heredar
    public void mostrarDatos(){                                                 //Sobre escritura es cuando no estan en la misma clase, Sobrecarga es cuando estan en la misma clase diferentes parametros
        System.out.println("Name: "+getName()+"\nlast name: "+getApellido()+"\nage: "+getEdad()+"\nand the number of the teacher is: "+nTeacher);
    }
}
