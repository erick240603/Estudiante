package mx.edu.itses.electricidad.ybee.estudiante;

public class Estudiante {

    private String nombre;
    private String apellido;
    private int edad;
    private String numeroIdentificacion;
    private String carrera;

    public Estudiante(String nombre, String apellido, int edad, String numeroIdentificacion, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.numeroIdentificacion = numeroIdentificacion;
        this.carrera = carrera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "---------------------------------\n" +
               "Nombre: " + nombre + " " + apellido + "\n" +
               "Edad: " + edad + " años\n" +
               "ID: " + numeroIdentificacion + "\n" +
               "Carrera: " + carrera + "\n" +
               "---------------------------------";
    }
}
