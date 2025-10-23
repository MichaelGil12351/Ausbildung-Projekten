
package Escuelita;

public class Profesor extends Persona{
    private String m_materias;

    
    public Profesor(){
        super();
        super.setM_edad(Metodos_Sueltos.giveNumber(30, 41));
        m_materias =  Constante.MATERIAS[Metodos_Sueltos.giveNumber(0, 2)];
    }
    public String getMaterias() {
        return m_materias;
    }

    public void setMaterias(String Materias) {
        this.m_materias = Materias;
    }

    @Override
    public void disponibilidad() {
        int probabilidad = Metodos_Sueltos.giveNumber(0, 101);
        if(probabilidad<=20) {
            super.setDisponibilidad(false);
        }else{
            super.setDisponibilidad(true);
        }
    }
    
}
