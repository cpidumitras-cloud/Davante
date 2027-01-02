import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciación con constructor por defecto
        ConsultaVeterinaria c1 = new ConsultaVeterinaria();
        System.out.println("Consulta por defecto: " + c1);

        // 2. Instanciación con constructor parametrizado
        ConsultaVeterinaria c2 = new ConsultaVeterinaria(
            "Dra. García", "Rex", LocalDate.of(2027, 1, 15), LocalTime.of(10, 30), 45.50
        );
        System.out.println("Consulta parametrizada: " + c2);

        // 3. Instanciación con constructor de copia
        ConsultaVeterinaria c3 = new ConsultaVeterinaria(c2);
        System.out.println("Copia de la consulta 2: " + c3);

        // Comprobación del método equals
        System.out.println("¿c2 es igual a c3?: " + c2.equals(c3)); // Devolverá true
        System.out.println("¿c1 es igual a c2?: " + c1.equals(c2)); // Devolverá false
    }
}