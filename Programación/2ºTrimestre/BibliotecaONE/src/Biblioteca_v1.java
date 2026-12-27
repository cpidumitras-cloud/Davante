import java.util.Objects;

/**
 * Proyecto Biblioteca - Versión 1.0
 * Basado en la Captura 1 del temario de JAVA.
 * Implementa las clases básicas (Libro, Usuario, Préstamo) con constructores
 * (por defecto, con parámetros, de copia), getters/setters, toString y equals.
 */
public class Biblioteca_v1 {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN BIBLIOTECA VERSIÓN 1.0 ===");

        // 1. Instanciación usando constructor por defecto y setters
        Libro libro1 = new Libro();
        libro1.setTitulo("Don Quijote de la Mancha");
        libro1.setAutor("Miguel de Cervantes");
        libro1.setIsbn("978-8424922443");
        libro1.setPrestado(false);

        // 2. Instanciación usando constructor con parámetros
        Usuario usuario1 = new Usuario("Juan", "Pérez Gómez", "12345678A", 101);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474728", true);

        // 3. Uso del constructor de copia
        Libro libroCopia = new Libro(libro1);
        Usuario usuarioCopia = new Usuario(usuario1);

        // 4. Creación de un Préstamo
        Prestamo prestamo1 = new Prestamo(libro2, usuario1, "2026-12-27");
        Prestamo prestamoCopia = new Prestamo(prestamo1);

        // Imprimir estados usando toString()
        System.out.println("\n--- Estado de Objetos (toString) ---");
        System.out.println("Libro 1: " + libro1);
        System.out.println("Libro 2: " + libro2);
        System.out.println("Libro Copia: " + libroCopia);
        System.out.println("Usuario 1: " + usuario1);
        System.out.println("Préstamo 1: " + prestamo1);

        // Verificación de equals y constructores de copia
        System.out.println("\n--- Pruebas de Comparación (equals) ---");
        System.out.println("¿libro1.equals(libroCopia)? " + libro1.equals(libroCopia));
        System.out.println("¿libro1.equals(libro2)? " + libro1.equals(libro2));
        System.out.println("¿usuario1.equals(usuarioCopia)? " + usuario1.equals(usuarioCopia));
        System.out.println("¿prestamo1.equals(prestamoCopia)? " + prestamo1.equals(prestamoCopia));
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

    // Constructor por defecto
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.isbn = "";
        this.prestado = false;
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, String isbn, boolean prestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.prestado = prestado;
    }

    // Constructor de copia
    public Libro(Libro otro) {
        if (otro != null) {
            this.titulo = otro.titulo;
            this.autor = otro.autor;
            this.isbn = otro.isbn;
            this.prestado = otro.prestado;
        }
    }

    // Getters y Setters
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
 * Clase Usuario
 */
class Usuario {
    private String nombre;
    private String apellidos;
    private String dni;
    private int numSocio;

    // Constructor por defecto
    public Usuario() {
        this.nombre = "";
        this.apellidos = "";
        this.dni = "";
        this.numSocio = 0;
    }

    // Constructor con parámetros
    public Usuario(String nombre, String apellidos, String dni, int numSocio) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.numSocio = numSocio;
    }

    // Constructor de copia
    public Usuario(Usuario otro) {
        if (otro != null) {
            this.nombre = otro.nombre;
            this.apellidos = otro.apellidos;
            this.dni = otro.dni;
            this.numSocio = otro.numSocio;
        }
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public int getNumSocio() { return numSocio; }
    public void setNumSocio(int numSocio) { this.numSocio = numSocio; }

    @Override
    public String toString() {
        return "Usuario [Nombre=" + nombre + " " + apellidos + ", DNI=" + dni + ", Nº Socio=" + numSocio + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario otro = (Usuario) obj;
        return numSocio == otro.numSocio &&
               Objects.equals(nombre, otro.nombre) &&
               Objects.equals(apellidos, otro.apellidos) &&
               Objects.equals(dni, otro.dni);
    }
}

/**
 * Clase Préstamo
 */
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private String fechaPrestamo;

    // Constructor por defecto
    public Prestamo() {
        this.libro = new Libro();
        this.usuario = new Usuario();
        this.fechaPrestamo = "";
    }

    // Constructor con parámetros
    public Prestamo(Libro libro, Usuario usuario, String fechaPrestamo) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
    }

    // Constructor de copia
    public Prestamo(Prestamo otro) {
        if (otro != null) {
            this.libro = (otro.libro != null) ? new Libro(otro.libro) : null;
            this.usuario = (otro.usuario != null) ? new Usuario(otro.usuario) : null;
            this.fechaPrestamo = otro.fechaPrestamo;
        }
    }

    // Getters y Setters
    public Libro getLibro() { return libro; }
    public void setLibro(Libro libro) { this.libro = libro; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(String fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    @Override
    public String toString() {
        return "Préstamo [Libro=" + (libro != null ? libro.getTitulo() : "N/A") +
               ", Usuario=" + (usuario != null ? usuario.getNombre() + " " + usuario.getApellidos() : "N/A") +
               ", Fecha=" + fechaPrestamo + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Prestamo otro = (Prestamo) obj;
        return Objects.equals(libro, otro.libro) &&
               Objects.equals(usuario, otro.usuario) &&
               Objects.equals(fechaPrestamo, otro.fechaPrestamo);
    }
}
