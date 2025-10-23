package Estudiantes;

public abstract class Persona {

    private String nombre;
    private int edad;

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    private char sexo;
   private  String [] NOMBRES_CHICOS= {"Alberto","Fernando","Michael","Jose","Carlos"};
   private  String [] NOMBRES_CHICAS= {"Carolina","Fernanda","Michel","Josefina","Carla"};
   private boolean asistencia;
   
    public Persona() {
        int sexoDeterminar=Metodos_Sueltos.generaNumeroAleatorio(0, 1);
        
        if(sexoDeterminar==0) {
            nombre = NOMBRES_CHICOS[Metodos_Sueltos.generaNumeroAleatorio(0,4)]; 
            sexo= 'H';
        }else{
            nombre = NOMBRES_CHICAS[Metodos_Sueltos.generaNumeroAleatorio(0,4)];
            sexo = 'M';
        }
        disponibilidad();
            
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public boolean isAsistencia() {
        return asistencia;
    }

    public void setAsistencia(boolean asistencia) {
        this.asistencia = asistencia;
    }


    
    public abstract void disponibilidad();

}
