package Escuelita;

public class Aula {

    private int m_ID;
    private Profesor profesor = new Profesor();
    private Estudiante[] estudiante;
    private String m_materia;
    
    private final int N_ESTUDIANTES = 20;

    public Aula() {
        m_ID = 1;
        profesor = new Profesor();
      
        estudiante = new Estudiante[N_ESTUDIANTES];
        
        m_materia = Constante.MATERIAS[Metodos_Sueltos.giveNumber(0, 2)];

    }
     
    public void crearEstudiante() {
        for (int i = 0; i < N_ESTUDIANTES; i++) {
            estudiante[i] = new Estudiante();
        }
    }

    private boolean AsistenciaEstudiante() {
        int disponible = 0;
        for (int i = 0; i < estudiante.length; i++) {
            disponible++;
        }

        if (disponible >= N_ESTUDIANTES / 2) {
            return true;
        } else {
            return false;
        }

    }

    public boolean darClases() {
        if (!profesor.isDisponibilidad()) {
            System.out.println("El profesor no esta disponible");
            return false;
        } else if (!profesor.getMaterias().equals(m_materia)) {
            System.out.println("El profesor de la materia no esta");
            return false;
        } else if (!AsistenciaEstudiante()) {
            System.out.println("no hay alumnos disponibles");
            return false;
        }
        System.out.println("Se puede dar clase");
        return true;
    }
 public void notas() {
        
        int chicosAprobados= 0;
        int chicasAprobadas= 0;
        for (int i = 0; i < estudiante.length; i++) {
            if(estudiante[i].getNota()>= 5){
                if(estudiante[i].getM_sexo()=='H'){
                    chicosAprobados++;
                }else {
                    chicasAprobadas++;
                }
                
                
                System.out.println(estudiante[i].toString());
            }
        }
        
        System.out.println("Hay "+ chicosAprobados+" chicos y "+ chicasAprobadas+" chicas aprobados/as!" );
    }
}
