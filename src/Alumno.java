public class Alumno {
    /* Atributos básicos que posee un estudiante con un encapsulamiento de carácter privado
     * El motivo de este encapsulamiento es debido a que queremos que los usuarios o el cliente
     * No pueda acceder a ellos de forma directa. */
    final private String nombre;
    final private String apellido;
    private int edad;
    final private int matricula;
    private String carrera;

    //Usamos un constructor sin parámetro para poder darle datos predefinidos a los objetos de la clase.
    public Alumno() {
        this.nombre = "";
        this.apellido = "";
        this.edad = 0;
        this.matricula = 0;
        this.carrera = "";
    }

    //Aquí usamos un constructor con parámetros para asignarle datos a nuestros objetos.
    /*Nota: La diferencia entre este y el otro constructor es que en el otro lo usamos para inicializar
     * datos por defecto para los objetos. En este le asignamos datos a los objetos pasándolos por parámetro.*/
    public Alumno(String nombre, String apellido, int edad, int matricula, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    //Creamos algunos getters para los objetos.
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    //Creamos algunos setters.
    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    /* No necesariamente todos los atributos deben tener un setter asociado.
     * Por ejemplo el número de mátricula si bien es algo que con el pasar del tiempo
     * Posiblemente pueda cambiarse, pero no es algo común o recurrente que suceda, lo mismo
     * Ocurre con el caso de los nombres, en cámbio la carrera y la edad es algo que
     * Es muy común o posible que pueda cambiarse con el tiempo.*/

    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", matricula=" + matricula +
                ", edad=" + edad +
                ", carrera='" + carrera + '\'' +
                '}';
    }

    /* Como se puede apreciar se pudo crear la clase Alumno sin dificultad, ya que
     * Implementamos la mayoría de los principios de la Programación Orientada a Objetos,
     * Por qué la clase cuenta con: Encapsulamiento, Atributos, Métodos, Constructores,
     * Getters, Setters y toString.*/
}

