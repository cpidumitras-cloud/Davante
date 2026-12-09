public class Curso {
    private int idCurso;
    private String nombre;
    private Asignatura[] asignaturas;

    public Curso() {
        this.idCurso = 0;
        this.nombre = "";
        this.asignaturas = new Asignatura[0];
    }

    public Curso(int idCurso, String nombre) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.asignaturas = new Asignatura[0];
    }

    public int getIdCurso() {
        return idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public Asignatura[] getAsignaturas() {
        return asignaturas;
    }
    //Metodos comunes
    @Override
    public String toString() {
        return "\nCurso:\n------------" +
               "\nID: " + this.idCurso +
               "\nNombre: " + this.nombre +
               "\nAsignaturas: " + java.util.Arrays.toString(this.asignaturas);
    }

    public static void main(String[] args) {
        Curso curso1 = new Curso(1, "1º Bachillerato");
        System.out.println(curso1);
    }
}
