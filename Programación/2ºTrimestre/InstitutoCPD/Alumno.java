public class Alumno {
    private String nombre;
    private String apellido;
    private String apellido2;
    private String dni;
    private int idAlumno;

    // Constructor vacío (recomendado si quieres crear objetos sin datos iniciales)
    public Alumno() {
    }

    // Constructor con parámetros
    public Alumno(String nombre, String apellido, String apellido2, String dni, int idAlumno) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apellido2 = apellido2;
        this.dni = dni;
        this.idAlumno = idAlumno;
    }

    // Constructor de copia
    public Alumno(Alumno a) {
        if (a != null) {
            this.nombre = a.nombre;
            this.apellido = a.apellido;
            this.apellido2 = a.apellido2;
            this.dni = a.dni;
            this.idAlumno = a.idAlumno;
        }
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getApellido2() {
        return apellido2;
    }

    public String getDni() {
        return dni;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    // Métodos comunes
    @Override
    public String toString() {
        return "\nAlumno:\n------------" +
               "\nID: " + this.idAlumno +
               "\nNombre: " + this.nombre +
               "\nApellido: " + this.apellido +
               "\nApellido 2: " + this.apellido2 +
               "\nDNI: " + this.dni;
    }

    public static void main(String[] args) {
        Alumno a = new Alumno("Juan", "Pérez", "García", "12345678A", 1);
        System.out.println(a);
    }
}
