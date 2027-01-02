import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * Clase que representa una consulta veterinaria.
 * Contiene información sobre el veterinario, el perro, la fecha, la hora y el precio.
 * 
 * Incluye:
 * - Constructores: por defecto, con parámetros y de copia.
 * - Getters y Setters para la encapsulación de atributos.
 * - Sobrescritura de los métodos toString() y equals().
 */
public class ConsultaVeterinaria {

    // Atributos privados (Encapsulación)
    private String veterinario;
    private String perro;
    private LocalDate fecha;
    private LocalTime hora;
    private double precio;

    /**
     * Constructor por defecto.
     * Inicializa la consulta con valores predeterminados válidos.
     */
    public ConsultaVeterinaria() {
        this.veterinario = "Sin asignar";
        this.perro = "Sin asignar";
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
        this.precio = 0.0;
    }

    /**
     * Constructor con parámetros.
     * 
     * @param veterinario Nombre del veterinario a cargo
     * @param perro       Nombre del perro atendido
     * @param fecha       Fecha de la consulta (LocalDate)
     * @param hora        Hora de la consulta (LocalTime)
     * @param precio      Precio de la consulta en euros
     */
    public ConsultaVeterinaria(String veterinario, String perro, LocalDate fecha, LocalTime hora, double precio) {
        this.veterinario = veterinario;
        this.perro = perro;
        this.fecha = fecha;
        this.hora = hora;
        setPrecio(precio); // Utiliza el setter para validar el precio
    }

    /**
     * Constructor de copia.
     * Crea un nuevo objeto independizando la memoria y copiando los atributos de otro objeto.
     * 
     * @param otra Objeto ConsultaVeterinaria del cual se copiarán los datos
     */
    public ConsultaVeterinaria(ConsultaVeterinaria otra) {
        if (otra != null) {
            this.veterinario = otra.veterinario;
            this.perro = otra.perro;
            this.fecha = otra.fecha;
            this.hora = otra.hora;
            this.precio = otra.precio;
        }
    }

    // ==========================================
    // GETTERS Y SETTERS
    // ==========================================

    public String getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(String veterinario) {
        this.veterinario = veterinario;
    }

    public String getPerro() {
        return perro;
    }

    public void setPerro(String perro) {
        this.perro = perro;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            this.precio = 0.0;
        }
    }

    // ==========================================
    // MÉTODOS SOBREESCRITOS (@Override)
    // ==========================================

    /**
     * Devuelve una representación legible en formato texto del objeto.
     */
    @Override
    public String toString() {
        return "ConsultaVeterinaria{" +
                "veterinario='" + veterinario + '\'' +
                ", perro='" + perro + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", precio=" + precio + "€" +
                '}';
    }

    /**
     * Compara dos objetos ConsultaVeterinaria para determinar si poseen los mismos valores.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ConsultaVeterinaria other = (ConsultaVeterinaria) obj;
        return Double.compare(other.precio, precio) == 0 &&
                Objects.equals(veterinario, other.veterinario) &&
                Objects.equals(perro, other.perro) &&
                Objects.equals(fecha, other.fecha) &&
                Objects.equals(hora, other.hora);
    }
}