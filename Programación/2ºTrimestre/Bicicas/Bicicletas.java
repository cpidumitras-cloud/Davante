public class Bicicletas {
    private int id_bicicletas;
    private date fecha_compra;
    private date fecha_ultima_revision;
    private enum estado_bicicleta {Activa, Baja, Averiada};

    //Constructores--------------------------------

    //Constructor con parametros
    public Bicicletas(int id_bicicletas, date fecha_compra, date fecha ultima_revision, estado_bicicleta estado) {
        this.id_bicicletas = id_bicicletas;
        this.fecha_compra = fecha_compra;
        this.fecha_ultima_revision = fecha_ultima_revision;
        this.estado = estado;
    }
    
}
