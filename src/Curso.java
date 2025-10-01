import java.util.ArrayList;

public class Curso {
    private String nombreCurso;
    private String codigoCurso;
    private ArrayList<Alumno> alumnos;

    public Curso(String nombreCurso, String codigoCurso) {
        this.nombreCurso = nombreCurso;
        this.codigoCurso = codigoCurso;
        this.alumnos = new ArrayList<>();
    }

    public boolean agregarAlumno(Alumno a) {
        if (!existeAlumno(a.getMatricula())) {
            alumnos.add(a);
            return true;
        } else {
            System.out.println("El alumno con matrícula " + a.getMatricula() + " ya está inscrito.");
            return false;
        }
    }

    public boolean eliminarAlumno(int matricula) {
        for (Alumno a : alumnos) {
            if (a.getMatricula() == matricula) {
                alumnos.remove(a);
                return true;
            }
        }
        return false;
    }

    public boolean existeAlumno(int matricula) {
        for (Alumno a : alumnos) {
            if (a.getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombreCurso).append(" (").append(codigoCurso).append(")\n");
        sb.append("Alumnos inscritos:\n");
        for (Alumno a : alumnos) {
            sb.append(a.toString()).append("\n");
        }
        return sb.toString();
    }
}
