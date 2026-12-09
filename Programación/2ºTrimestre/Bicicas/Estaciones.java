public class Estaciones {
    private int id_estaciones;
    private String dirreccion;
    private int capacidad_actual;
    private int capacidad_maxima;

    //Constructores--------------------------------

    //Constructor con parametros
    public Estaciones(int id_estaciones, String dirreccion, int capacidad_actual, int capacidad_maxima) {
        this.id_estaciones = id_estaciones;
        this.dirreccion = dirreccion;
        this.capacidad_actual = capacidad_actual;
        this.capacidad_maxima = capacidad_maxima;
    }

    //Getters y setters

    //Getters
    public int getId_estaciones() {
        return id_estaciones;
    }
    public String getDirreccion() {
        return dirreccion;
    }
    public int getCapacidad_actual() {
        return capacidad_actual;
    }
    public int getCapacidad_maxima() {
        return capacidad_maxima;
    }

    //Setters
    public void setId_estaciones(int id_estaciones) {
        this.id_estaciones = id_estaciones;
    }
    public void setDirreccion(String dirreccion) {
        this.dirreccion = dirreccion;
    }
    public void setCapacidad_actual(int capacidad_actual) {
        this.capacidad_actual = capacidad_actual;
    }
    public void setCapacidad_maxima(int capacidad_maxima) {
        this.capacidad_maxima = capacidad_maxima;
    }
    
}
