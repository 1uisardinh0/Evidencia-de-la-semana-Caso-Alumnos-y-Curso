public class Main {
    public static void main(String[] args) {

        Curso curso = new Curso("POO", "INF-2025");

        Alumno a1 = new Alumno("Luis", "Villalobos", 20, 267113459, "Ing. Civil Informática");
        Alumno a2 = new Alumno("Felipe", "Goméz", 20, 218536956, "Ing. Civil Informática");
        Alumno a3 = new Alumno("Pedro", "San Martin", 23, 194567568, "Ing. Civil Informática");
        Alumno a4 = new Alumno("Ana", "Fernandez", 19, 223455434, "Ing. Civil Informática");
        Alumno a5 = new Alumno("Emiliano", "Martínez", 22, 203334445, "Ing. Civil Informática");

        curso.agregarAlumno(a1);
        curso.agregarAlumno(a2);
        curso.agregarAlumno(a3);
        curso.agregarAlumno(a4);
        curso.agregarAlumno(a5);

        //¿Qué pasa si intentamos agregar un Alumno que ya se encuentra en la lista?
        curso.agregarAlumno(a1);

        System.out.println(curso);


        int matriculaBuscada = 267113459;
        System.out.println("¿El alumno con matrícula " + matriculaBuscada + " está en el curso?: " +
                curso.existeAlumno(matriculaBuscada));

        curso.eliminarAlumno(267113459);

        System.out.println("\nDespués de eliminar matrícula 267113459:");
        System.out.println(curso);
    }
}
