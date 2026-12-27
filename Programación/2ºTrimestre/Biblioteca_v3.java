import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Proyecto Biblioteca - Versión 3.0
 * Basado en la Captura 3 del temario de JAVA.
 * Implementa Abstracción: Persona (clase abstracta con método abstracto consultarLibros),
 * desarrollo de consultarLibros en Usuario y Trabajador, y la clase gestora Biblioteca.
 */
public class Biblioteca_v3 {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN BIBLIOTECA VERSIÓN 3.0 (ABSTRACCIÓN) ===");

        // Instanciación de la gestora Biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Municipal");

        // Crear Libros
        Libro l1 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "978-8424922443");
        Libro l2 = new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474728");
        Libro l3 = new Libro("El Principito", "Antoine de Saint-Exupéry", "978-0156013987");

        miBiblioteca.agregarLibro(l1);
        miBiblioteca.agregarLibro(l2);
        miBiblioteca.agregarLibro(l3);

        // Crear Usuario y Trabajador
        Usuario u1 = new Usuario("Laura", "Sánchez Pérez", "44556677D", 301);
        Trabajador t1 = new Trabajador("Pedro", "Gómez Navarro", "88990011E", "Encargado de Préstamos", "EMP-002");

        miBiblioteca.registrarPersona(u1);
        miBiblioteca.registrarPersona(t1);

        // Realizar préstamos desde la biblioteca
        miBiblioteca.realizarPrestamo(l1, u1, t1, "2026-12-27");
        miBiblioteca.realizarPrestamo(l2, u1, t1, "2026-12-27");

        // Demostración de Polimorfismo llamando al método abstracto consultarLibros()
        System.out.println("\n--- Ejecución del Método Abstracto consultarLibros() ---");
        for (Persona p : miBiblioteca.getListaPersonas()) {
            p.consultarLibros(); // Llamada polimórfica
            System.out.println();
        }
    }
}

/**
 * Clase Abstracta Persona
 */
abstract class Persona {
    private String nombre;
    private String apellidos;
    private String dni;

    public Persona() {
        this.nombre = "";
        this.apellidos = "";
        this.dni = "";
    }

    public Persona(String nombre, String apellidos, String dni) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
    }

    public Persona(Persona otra) {
        if (otra != null) {
            this.nombre = otra.nombre;
            this.apellidos = otra.apellidos;
            this.dni = otra.dni;
        }
    }

    // Método abstracto obligatorio para las subclases
    public abstract void consultarLibros();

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
 * Subclase Usuario (Implementa consultarLibros)
 */
class Usuario extends Persona {
    private int numSocio;
    private List<Libro> librosPrestados;

    public Usuario() {
        super();
        this.numSocio = 0;
        this.librosPrestados = new ArrayList<>();
    }

    public Usuario(String nombre, String apellidos, String dni, int numSocio) {
        super(nombre, apellidos, dni);
        this.numSocio = numSocio;
        this.librosPrestados = new ArrayList<>();
    }

    public Usuario(Usuario otro) {
        super(otro);
        if (otro != null) {
            this.numSocio = otro.numSocio;
            this.librosPrestados = new ArrayList<>(otro.librosPrestados);
        }
    }

    public void agregarLibroPrestado(Libro l) {
        this.librosPrestados.add(l);
    }

    public List<Libro> getLibrosPrestados() { return librosPrestados; }

    // Desarrollo del método abstracto para Usuario
    @Override
    public void consultarLibros() {
        System.out.println("Libros que el usuario " + getNombre() + " " + getApellidos() + " (Socio Nº " + numSocio + ") tiene prestados:");
        if (librosPrestados.isEmpty()) {
            System.out.println("  - No tiene ningún libro prestado en este momento.");
        } else {
            for (Libro l : librosPrestados) {
                System.out.println("  - " + l.getTitulo() + " (Autor: " + l.getAutor() + ")");
            }
        }
    }

    public int getNumSocio() { return numSocio; }
    public void setNumSocio(int numSocio) { this.numSocio = numSocio; }

    @Override
    public String toString() {
        return super.toString() + " -> Usuario [Nº Socio=" + numSocio + ", Cant. Libros=" + librosPrestados.size() + "]";
    }
}

/**
 * Subclase Trabajador (Implementa consultarLibros)
 */
class Trabajador extends Persona {
    private String puesto;
    private String codigoEmpleado;
    private List<Prestamo> prestamosGestionados;

    public Trabajador() {
        super();
        this.puesto = "";
        this.codigoEmpleado = "";
        this.prestamosGestionados = new ArrayList<>();
    }

    public Trabajador(String nombre, String apellidos, String dni, String puesto, String codigoEmpleado) {
        super(nombre, apellidos, dni);
        this.puesto = puesto;
        this.codigoEmpleado = codigoEmpleado;
        this.prestamosGestionados = new ArrayList<>();
    }

    public Trabajador(Trabajador otro) {
        super(otro);
        if (otro != null) {
            this.puesto = otro.puesto;
            this.codigoEmpleado = otro.codigoEmpleado;
            this.prestamosGestionados = new ArrayList<>(otro.prestamosGestionados);
        }
    }

    public void registrarPrestamoGestionado(Prestamo p) {
        this.prestamosGestionados.add(p);
    }

    // Desarrollo del método abstracto para Trabajador
    @Override
    public void consultarLibros() {
        System.out.println("Libros prestados a los usuarios por el trabajador " + getNombre() + " (" + puesto + "):");
        if (prestamosGestionados.isEmpty()) {
            System.out.println("  - No ha registrado ningún préstamo todavía.");
        } else {
            for (Prestamo p : prestamosGestionados) {
                System.out.println("  - Libro: '" + p.getLibro().getTitulo() + "' prestado a: " +
                                   p.getUsuario().getNombre() + " " + p.getUsuario().getApellidos() +
                                   " en fecha: " + p.getFechaPrestamo());
            }
        }
    }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }

    @Override
    public String toString() {
        return super.toString() + " -> Trabajador [Puesto=" + puesto + ", Código=" + codigoEmpleado + "]";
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

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.prestado = false;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public boolean isPrestado() { return prestado; }
    public void setPrestado(boolean prestado) { this.prestado = prestado; }
}

/**
 * Clase Préstamo
 */
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private Trabajador trabajador;
    private String fechaPrestamo;

    public Prestamo(Libro libro, Usuario usuario, Trabajador trabajador, String fechaPrestamo) {
        this.libro = libro;
        this.usuario = usuario;
        this.trabajador = trabajador;
        this.fechaPrestamo = fechaPrestamo;
    }

    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }
    public Trabajador getTrabajador() { return trabajador; }
    public String getFechaPrestamo() { return fechaPrestamo; }
}

/**
 * Clase Biblioteca (Gestora del sistema)
 */
class Biblioteca {
    private String nombre;
    private List<Libro> catalogoLibros;
    private List<Persona> listaPersonas;
    private List<Prestamo> listaPrestamos;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.catalogoLibros = new ArrayList<>();
        this.listaPersonas = new ArrayList<>();
        this.listaPrestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        catalogoLibros.add(libro);
    }

    public void registrarPersona(Persona persona) {
        listaPersonas.add(persona);
    }

    public void realizarPrestamo(Libro libro, Usuario usuario, Trabajador trabajador, String fecha) {
        if (!libro.isPrestado()) {
            libro.setPrestado(true);
            Prestamo p = new Prestamo(libro, usuario, trabajador, fecha);
            listaPrestamos.add(p);
            usuario.agregarLibroPrestado(libro);
            trabajador.registrarPrestamoGestionado(p);
            System.out.println("Préstamo realizado con éxito: '" + libro.getTitulo() + "' a " + usuario.getNombre());
        } else {
            System.out.println("El libro '" + libro.getTitulo() + "' ya se encuentra prestado.");
        }
    }

    public List<Persona> getListaPersonas() { return listaPersonas; }
}
