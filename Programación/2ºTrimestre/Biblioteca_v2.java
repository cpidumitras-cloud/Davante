import java.util.Objects;

/**
 * Proyecto Biblioteca - Versión 2.0
 * Basado en la Captura 2 del temario de JAVA.
 * Implementa el mecanismo de Herencia: Persona (Padre), Usuario y Trabajador (Hijos).
 */
public class Biblioteca_v2 {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN BIBLIOTECA VERSIÓN 2.0 (HERENCIA) ===");

        // 1. Instanciación de Usuario (Hijo de Persona)
        Usuario u1 = new Usuario("Ana", "Martínez López", "87654321B", 202);

        // 2. Instanciación de Trabajador (Hijo de Persona)
        Trabajador t1 = new Trabajador("Carlos", "Ruiz Gómez", "11223344C", "Bibliotecario", "EMP-001");

        // 3. Demostración de constructores de copia en clases heredadas
        Usuario uCopia = new Usuario(u1);
        Trabajador tCopia = new Trabajador(t1);

        // 4. Instanciación de Libro y Préstamo
        Libro libro1 = new Libro("Fahrenheit 451", "Ray Bradbury", "978-1451673319", true);
        Prestamo prestamo1 = new Prestamo(libro1, u1, t1, "2026-12-27");

        // Polimorfismo: Tratamiento como Persona
        Persona p1 = u1;
        Persona p2 = t1;

        System.out.println("\n--- Muestra de Datos (toString con Herencia) ---");
        System.out.println("Persona (Usuario): " + p1);
        System.out.println("Persona (Trabajador): " + p2);
        System.out.println("Préstamo: " + prestamo1);

        System.out.println("\n--- Pruebas de Comparación (equals) ---");
        System.out.println("¿u1.equals(uCopia)? " + u1.equals(uCopia));
        System.out.println("¿t1.equals(tCopia)? " + t1.equals(tCopia));
    }
}

/**
 * Clase Padre: Persona
 */
class Persona {
    private String nombre;
    private String apellidos;
    private String dni;

    // Constructor por defecto
    public Persona() {
        this.nombre = "";
        this.apellidos = "";
        this.dni = "";
    }

    // Constructor con parámetros
    public Persona(String nombre, String apellidos, String dni) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
    }

    // Constructor de copia
    public Persona(Persona otra) {
        if (otra != null) {
            this.nombre = otra.nombre;
            this.apellidos = otra.apellidos;
            this.dni = otra.dni;
        }
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    @Override
    public String toString() {
        return "Persona [Nombre=" + nombre + " " + apellidos + ", DNI=" + dni + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Persona otra = (Persona) obj;
        return Objects.equals(nombre, otra.nombre) &&
               Objects.equals(apellidos, otra.apellidos) &&
               Objects.equals(dni, otra.dni);
    }
}

/**
 * Clase Hija: Usuario (Hereda de Persona)
 */
class Usuario extends Persona {
    private int numSocio;

    // Constructor por defecto
    public Usuario() {
        super();
        this.numSocio = 0;
    }

    // Constructor con parámetros
    public Usuario(String nombre, String apellidos, String dni, int numSocio) {
        super(nombre, apellidos, dni);
        this.numSocio = numSocio;
    }

    // Constructor de copia
    public Usuario(Usuario otro) {
        super(otro);
        if (otro != null) {
            this.numSocio = otro.numSocio;
        }
    }

    // Getter y Setter
    public int getNumSocio() { return numSocio; }
    public void setNumSocio(int numSocio) { this.numSocio = numSocio; }

    @Override
    public String toString() {
        return super.toString() + " -> Usuario [Nº Socio=" + numSocio + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Usuario otro = (Usuario) obj;
        return numSocio == otro.numSocio;
    }
}

/**
 * Clase Hija: Trabajador (Hereda de Persona)
 */
class Trabajador extends Persona {
    private String puesto;
    private String codigoEmpleado;

    // Constructor por defecto
    public Trabajador() {
        super();
        this.puesto = "";
        this.codigoEmpleado = "";
    }

    // Constructor con parámetros
    public Trabajador(String nombre, String apellidos, String dni, String puesto, String codigoEmpleado) {
        super(nombre, apellidos, dni);
        this.puesto = puesto;
        this.codigoEmpleado = codigoEmpleado;
    }

    // Constructor de copia
    public Trabajador(Trabajador otro) {
        super(otro);
        if (otro != null) {
            this.puesto = otro.puesto;
            this.codigoEmpleado = otro.codigoEmpleado;
        }
    }

    // Getters y Setters
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }

    @Override
    public String toString() {
        return super.toString() + " -> Trabajador [Puesto=" + puesto + ", Código=" + codigoEmpleado + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Trabajador otro = (Trabajador) obj;
        return Objects.equals(puesto, otro.puesto) &&
               Objects.equals(codigoEmpleado, otro.codigoEmpleado);
    }
}

/**
 * Clase Libro
 */
class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean prestado;

    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.isbn = "";
        this.prestado = false;
    }

    public Libro(String titulo, String autor, String isbn, boolean prestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.prestado = prestado;
    }

    public Libro(Libro otro) {
        if (otro != null) {
            this.titulo = otro.titulo;
            this.autor = otro.autor;
            this.isbn = otro.isbn;
            this.prestado = otro.prestado;
        }
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public boolean isPrestado() { return prestado; }
    public void setPrestado(boolean prestado) { this.prestado = prestado; }

    @Override
    public String toString() {
        return "Libro [Título=" + titulo + ", Autor=" + autor + ", ISBN=" + isbn + ", Prestado=" + prestado + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Libro otro = (Libro) obj;
        return prestado == otro.prestado &&
               Objects.equals(titulo, otro.titulo) &&
               Objects.equals(autor, otro.autor) &&
               Objects.equals(isbn, otro.isbn);
    }
}

/**
 * Clase Préstamo
 */
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private Trabajador trabajador;
    private String fechaPrestamo;

    public Prestamo() {
        this.libro = new Libro();
        this.usuario = new Usuario();
        this.trabajador = new Trabajador();
        this.fechaPrestamo = "";
    }

    public Prestamo(Libro libro, Usuario usuario, Trabajador trabajador, String fechaPrestamo) {
        this.libro = libro;
        this.usuario = usuario;
        this.trabajador = trabajador;
        this.fechaPrestamo = fechaPrestamo;
    }

    public Prestamo(Prestamo otro) {
        if (otro != null) {
            this.libro = (otro.libro != null) ? new Libro(otro.libro) : null;
            this.usuario = (otro.usuario != null) ? new Usuario(otro.usuario) : null;
            this.trabajador = (otro.trabajador != null) ? new Trabajador(otro.trabajador) : null;
            this.fechaPrestamo = otro.fechaPrestamo;
        }
    }

    public Libro getLibro() { return libro; }
    public void setLibro(Libro libro) { this.libro = libro; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Trabajador getTrabajador() { return trabajador; }
    public void setTrabajador(Trabajador trabajador) { this.trabajador = trabajador; }

    public String getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(String fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    @Override
    public String toString() {
        return "Préstamo [Libro=" + (libro != null ? libro.getTitulo() : "N/A") +
               ", Usuario=" + (usuario != null ? usuario.getNombre() : "N/A") +
               ", Gestionado por=" + (trabajador != null ? trabajador.getNombre() : "N/A") +
               ", Fecha=" + fechaPrestamo + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Prestamo otro = (Prestamo) obj;
        return Objects.equals(libro, otro.libro) &&
               Objects.equals(usuario, otro.usuario) &&
               Objects.equals(trabajador, otro.trabajador) &&
               Objects.equals(fechaPrestamo, otro.fechaPrestamo);
    }
}
