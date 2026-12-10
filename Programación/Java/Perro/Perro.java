/**
*   Esta clase representa a un objeto de tipo "Perro" en la
*   consulta de un veterinario
*   @author Christian 314159
*   @version 1.0
*/
public class Perro {
    //Propiedades de la clase
    private String nombre;
    private String raza;
    private String color;
    private int edad;

    //Metodos de la clase:

    //Constructores -----------------------------

    

    public Perro(String nombre, String raza, String color, int edad ){
        this.nombre = nombre;
        this.raza = raza;
        this.color = color;
        this.edad = edad;
    }

    @Override 
    public String toString(){
        "\nNombre\n---"
        return "\nPerro:\n----" + this.nombre +
                "\nRaza\n---"   + this.raza +
                "\nColor\n---"  + this.color +
                "\nEdad\n---"   + this.edad +
    }

    @Override 

    public boolean equals (object o){
        if(o == null) return false;
        if(o == this) return false;
        if(!(o.getClass().equals(this.getClass()))) return false;
    }

    //Llegados a este punto, nos hemos asegurado de que nos han pasado un objeto de tipo perro
    Perro p = (Perro) o;

    //Comparo campo a campo
    return (this.nombre.equals(this.getClass)) && this.raza.equals(p.raza) &&
            this.color.equals(p.color) && this.edad.equals(p.edad);
    public static void main(String[] args) {
        Perro Sanxe = new Perro("Sanxe", "Socialista", "Rojo", 8);
        Perro Bego = new Perro("Bego", "SocialistaPremium", "RojoPuton", 7);

        Perro auxiliar = new Perro();
        Perro copiaSanche = new Perro(Sanxe);

        System.out.println(sanxe.toString);
        System.out.println(bego);
        System.out.println(auxiliar);

        auxiliar.setNombre("Abascal");
        auxiliar.setRaza("Española");
        auxiliar.setColor("Rojisimo");
        auxiliar.setEdad("2");
    }
}
