package Estudiantes;

public class Aula {

    private int id;
    private Profesor profesor;
    private Alumno[] alumnos;
    private String materia;

    final int MAX_ESTUDIANTES = 20;

    public Aula() {

        id = 1;
        profesor = new Profesor();

        alumnos = new Alumno[MAX_ESTUDIANTES];
        creaAlumno();
        materia = Constantes.MATERIAS[Metodos_Sueltos.generaNumeroAleatorio(0, 2)];
    }

    private void creaAlumno() {
        for (int i = 0; i < alumnos.length; i++) {
            alumnos[i] = new Alumno();
        }

    }

    private boolean asistenciaAlumnos() {

        int cuentaAsistencias = 0;

        for (int i = 0; i < alumnos.length; i++) {
            if (alumnos[i].isAsistencia()) {
                cuentaAsistencias++;
            }
        }

        if (cuentaAsistencias >= ((int) MAX_ESTUDIANTES / 2)) {
            return true;
        } else {
            return false;
        }

    }

    public boolean darClase() {
        if (!profesor.isAsistencia()) {
            System.out.println("El profesor no esta disponible");
            return false;
        } else if (!profesor.getMateria().equals(materia)) {
            System.out.println("La materia del profesor y del aula no coiciden");
            return false;
        } else if (!asistenciaAlumnos()) {
            System.out.println("La asistencia no es suficiente");
            return false;
        }
       
            System.out.println("Se puede dar clase");
            return true;
        
    }
    
    
    public void notas() {
        
        int chicosAprobados= 0;
        int chicasAprobadas= 0;
        for (int i = 0; i < alumnos.length; i++) {
            if(alumnos[i].getNota()>= 5){
                if(alumnos[i].getSexo()=='H'){
                    chicosAprobados++;
                }else {
                    chicasAprobadas++;
                }
                
                
                System.out.println(alumnos[i].toString());
            }
        }
        
        System.out.println("Hay "+ chicosAprobados+"                                                                        chicos y "+ chicasAprobadas+" chicas aprobados/as!" );
    }
}