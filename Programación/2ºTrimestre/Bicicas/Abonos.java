public class Abonos {
    private String id_abonos;
    private String id_tipoAbonos;
    private Date fecha_inicio;
    private Date fecha_fin;
    private double importe;
    private String id_usuarios;

    //Constructores--------------------------------

    //Constructor con parametros

    //Getters y setters

    //Getters
    public String getId_abonos() {
        return id_abonos;
    }
    public String getId_tipoAbonos() {
        return id_tipoAbonos;
    }
    public Date getFecha_inicio() {
        return fecha_inicio;
    }
    public Date getFecha_fin() {
        return fecha_fin;
    }
    public double getImporte() {
        return importe;
    }
    public String getId_usuarios() {
        return id_usuarios;
    }

    //Setters
    public void setId_abonos(String id_abonos) {
        this.id_abonos = id_abonos;
    }
    public void setId_tipoAbonos(String id_tipoAbonos) {
        this.id_tipoAbonos = id_tipoAbonos;
    }
    public void setFecha_inicio(Date fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }
    public void setFecha_fin(Date fecha_fin) {
        this.fecha_fin = fecha_fin;
    }
    public void setImporte(double importe) {
        this.importe = importe;
    }
    public void setId_usuarios(String id_usuarios) {
        this.id_usuarios = id_usuarios;
    }
    
}
