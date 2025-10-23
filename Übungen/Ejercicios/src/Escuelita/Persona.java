package Escuelita;

public abstract class Persona {

    private String m_nombre;
    private int m_edad;
    private char m_sexo;
    private boolean m_disponibilidad;
    private String[] nombresChicos = {"Michael", "An", "Simon", "Adrian", "Daniel", "Ohmed"};
    private String[] nombresChicas = {"Anabel", "Kathrin", "Melissa", "Leticia", "Maria", "Josefa"};
    private boolean asistencia;

    public Persona() {
        int determinarSexo = Metodos_Sueltos.giveNumber(0, 2);

        if (determinarSexo == 1) {
            m_sexo = 'H';
            m_nombre = nombresChicos[Metodos_Sueltos.giveNumber(1, 6)];
        } else {
            m_sexo = 'F';
            m_nombre = nombresChicas[Metodos_Sueltos.giveNumber(1, 6)];
        }
        disponibilidad();

    }

    public boolean isDisponibilidad() {
        return m_disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.m_disponibilidad = disponibilidad;
    }

    public String getM_nombre() {
        return m_nombre;
    }

    public void setM_nombre(String m_nombre) {
        this.m_nombre = m_nombre;
    }

    public int getM_edad() {
        return m_edad;
    }

    public void setM_edad(int m_edad) {
        this.m_edad = m_edad;
    }

    public char getM_sexo() {
        return m_sexo;
    }

    public boolean isAsistencia() {
        return asistencia;
    }

    public void setAsistencia(boolean asistencia) {
        this.asistencia = asistencia;
    }

    public void setM_sexo(char m_sexo) {
        this.m_sexo = m_sexo;
    }

    public abstract void disponibilidad();
}
