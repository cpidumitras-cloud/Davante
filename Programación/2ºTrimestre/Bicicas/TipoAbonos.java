public class TipoAbonos {
    private int id_tipoAbono;
    private double precio;
    private int duracion;
    private String nombre;
    private String descripcion;

    //Constructores--------------------------------

    //Constructor con parametros
    public TipoAbonos(int id_tipoAbono, double precio, int duracion, String nombre, String descripcion) {
        this.id_tipoAbono = id_tipoAbono;
        this.precio = precio;
        this.duracion = duracion;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    //Getters y setters

    //Getters
    public int getId_tipoAbono() {
        return id_tipoAbono;
    }
    public double getPrecio() {
        return precio;
    }
    public int getDuracion() {
        return duracion;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }

    //Setters
    public void setId_tipoAbono(int id_tipoAbono) {
        this.id_tipoAbono = id_tipoAbono;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
