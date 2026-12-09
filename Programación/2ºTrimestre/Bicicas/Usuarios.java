public class Usuarios {
    private String id_usuarios;
    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String mail;
    private String fechaRegistro;
    private Enum estado;
    private String comentarios;

    //Constructores--------------------------------

    //Constructor con parametros



    //Getters y setters

    //Getters

    public String getId_usuarios() {
        return id_usuarios;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getMail() {
        return mail;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public Enum getEstado() {
        return estado;
    }

    public String getComentarios() {
        return comentarios;
    }

    //Setters

    public void setId_usuarios(String id_usuarios){
        this.id_usuarios = id_usuarios;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setDni(String dni){
        this.dni = dni;
    }

    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    public void setEstado(Enum estado) {
        this.estado = estado;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }
}
