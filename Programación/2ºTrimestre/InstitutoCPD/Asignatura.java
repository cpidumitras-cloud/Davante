public class Asignatura {
    private int idAsignatura;
    private String nombre;
    private int horas;
    private int curso; //Si es para 1º o 2º
    //Constructores vacios ------------------------------------------------------------
    public Asignatura() {
        this.idAsignatura = 0;
        this.nombre = "";
        this.horas = 0;
        this.curso = 0;
    }
    //Constructores con parametros ------------------------------------------------------------
    public Asignatura(int idAsignatura, String nombre, int horas, int curso) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
        this.horas = horas;
        this.curso = curso;
        if(curso <1 || curso >2){
            this.curso = 0; //No metemos un curso erroneo, lo dejamos a 0
        }
    }
    //Getters y setters ------------------------------------------------------------
    public int getIdAsignatura() {
        return idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHoras() {
        return horas;
    }

    public int getCurso() {
        return curso;
    }
    @Override
    public String toString() {
        return "\nAsignatura:\n------------" +
               "\nID: " + this.idAsignatura +
               "\nNombre: " + this.nombre +
               "\nHoras: " + this.horas +
               "\nCurso: " + this.curso;
    }
    public Boolean equals(Asignatura a) {
        if (a == null) {
            return false;
        } else {
            return this.idAsignatura == a.idAsignatura &&
                   this.nombre.equals(a.nombre) &&
                   this.horas == a.horas &&
                   this.curso == a.curso;
        }
    }
    public static void main(String[] args) {
        Asignatura asignatura1 = new Asignatura(1, "Matemáticas", 4, 2);
        System.out.println(asignatura1);

        Asignatura asignatura2 = new Asignatura(2, "Lengua", 3, 1);
        System.out.println(asignatura2);
    }
}
