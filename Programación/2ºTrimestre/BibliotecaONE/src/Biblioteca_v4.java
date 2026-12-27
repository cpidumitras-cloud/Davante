import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Proyecto Biblioteca - Versión 4.0
 * Basado en la Captura 4 del temario de JAVA.
 * Implementa el mecanismo de Interfaces: Interfaz Notificable y Autenticable implementada por Persona.
 */
public class Biblioteca_v4 {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN BIBLIOTECA VERSIÓN 4.0 (INTERFACES) ===");

        // Instanciación del sistema Biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Central v4.0");

        // Crear Usuarios y Trabajadores
        Usuario u1 = new Usuario("Marta", "García Fernández", "77889900F", 401, "mgarcia", "usr1234");
        Trabajador t1 = new Trabajador("Javier", "López Torres", "33445566G", "Director", "EMP-003", "jlopez", "adminPass");

        miBiblioteca.registrarPersona(u1);
        miBiblioteca.registrarPersona(t1);

        System.out.println("\n--- Pruebas de Autenticación y Notificación via Interfaz ---");

        // Autenticar Usuario
        boolean authUsuario = u1.autenticar("mgarcia", "usr1234");
        System.out.println("¿Autenticación usuario mgarcia exitosa? " + authUsuario);
        u1.notificar("Recuerda devolver tus libros antes del próximo viernes.");

        System.out.println();

        // Autenticar Trabajador
        boolean authTrabajador = t1.autenticar("jlopez", "adminPass");
        System.out.println("¿Autenticación trabajador jlopez exitosa? " + authTrabajador);
        t1.notificar("Se ha programado el inventario general para mañana.");

        // Prueba de polimorfismo mediante la Interfaz
        System.out.println("\n--- Notificación Polimórfica utilizando las Interfaces ---");
        List<Notificable> listaNotificables = new ArrayList<>();
        listaNotificables.add(u1);
        listaNotificables.add(t1);

        for (Notificable n : listaNotificables) {
            n.notificar("Aviso del sistema de biblioteca.");
        }
    }
}

/**
 * Interfaz Autenticable (Según snippet de código de la Captura 4)
 */
interface Autenticable {
    boolean autenticar(String usuario, String password);
}

/**
 * Interfaz Notificable (Según lista de requisitos de la Captura 4)
 */
interface Notificable {
    void notificar(String mensaje);
}

/**
 * Clase Abstracta Persona que implementa Notificable y Autenticable
 */
abstract class Persona implements Autenticable, Notificable {
    private String nombre;
    private String apellidos;
    private String dni;
    private String username;
    private String password;

    public Persona() {
        this.nombre = "";
        this.apellidos = "";
        this.dni = "";
        this.username = "";
        this.password = "";
    }

    public Persona(String nombre, String apellidos, String dni, String username, String password) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.username = username;
        this.password = password;
    }

    // Método abstracto de la versión 3.0
    public abstract void consultarLibros();

    // Implementación del método de la interfaz Autenticable
    @Override
    public boolean autenticar(String usuario, String password) {
        return Objects.equals(this.username, usuario) && Objects.equals(this.password, password);
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getDni() { return dni; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}

/**
 * Clase Usuario (Hijo de Persona)
 */
class Usuario extends Persona {
    private int numSocio;

    public Usuario(String nombre, String apellidos, String dni, int numSocio, String username, String password) {
        super(nombre, apellidos, dni, username, password);
        this.numSocio = numSocio;
    }

    @Override
    public void consultarLibros() {
        System.out.println("Consulta de libros de usuario: " + getNombre());
    }

    // Método notificar implementando el requisito de texto especificado en la Captura 4
    @Override
    public void notificar(String mensaje) {
        System.out.println("Mensaje para el usuario: " + mensaje);
    }

    public int getNumSocio() { return numSocio; }
}

/**
 * Clase Trabajador (Hijo de Persona)
 */
class Trabajador extends Persona {
    private String puesto;
    private String codigoEmpleado;

    public Trabajador(String nombre, String apellidos, String dni, String puesto, String codigoEmpleado, String username, String password) {
        super(nombre, apellidos, dni, username, password);
        this.puesto = puesto;
        this.codigoEmpleado = codigoEmpleado;
    }

    @Override
    public void consultarLibros() {
        System.out.println("Consulta de préstamos gestionados por trabajador: " + getNombre());
    }

    // Método notificar implementando el requisito de texto especificado en la Captura 4
    @Override
    public void notificar(String mensaje) {
        System.out.println("Mensaje para el trabajador: " + mensaje);
    }

    public String getPuesto() { return puesto; }
    public String getCodigoEmpleado() { return codigoEmpleado; }
}

/**
 * Clase Libro
 */
class Libro {
    private String titulo;
    private String autor;
    private String isbn;

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getTitulo() { return titulo; }
}

/**
 * Clase Préstamo
 */
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private Trabajador trabajador;

    public Prestamo(Libro libro, Usuario usuario, Trabajador trabajador) {
        this.libro = libro;
        this.usuario = usuario;
        this.trabajador = trabajador;
    }
}

/**
 * Clase Biblioteca
 */
class Biblioteca {
    private String nombre;
    private List<Persona> listaPersonas;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.listaPersonas = new ArrayList<>();
    }

    public void registrarPersona(Persona p) {
        listaPersonas.add(p);
    }

    public List<Persona> getListaPersonas() { return listaPersonas; }
}
