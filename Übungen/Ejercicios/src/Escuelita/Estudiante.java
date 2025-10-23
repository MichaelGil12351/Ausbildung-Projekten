
package Escuelita;


public class Estudiante extends Persona{
   private int nota;

    
     public Estudiante() {
        super();
        nota = Metodos_Sueltos.giveNumber(0, 11);
        super.setM_edad(Metodos_Sueltos.giveNumber(10, 15));
     }
    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    @Override
    public void disponibilidad() {
        int probabilidad = Metodos_Sueltos.giveNumber(0, 100);
        if(probabilidad<=50) {
            super.setDisponibilidad(false);
        }else{
            super.setDisponibilidad(true);
        }
    }
    
    
    public String toString() {
        return "Nombre: " + super.getM_nombre()+ ", sexo: "+ super.getM_sexo() + ",nota: "+ nota;
    }
    
    
}
