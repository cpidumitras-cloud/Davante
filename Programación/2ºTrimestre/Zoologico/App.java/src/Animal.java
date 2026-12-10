public class Animal {
    private String nombre;
    private int edad;
    //Constructores
    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Animal() {
        this.nombre = "";
        this.edad = -1;
    }

    public Animal(Animal a){
        this.nombre = a.nombre;
        this.edad = a.edad;
    }

    public Animal(String nombre) {
        this.nombre = nombre;
        this.edad = -1;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 0) this.edad= -1;
        else this.edad = edad;
        }
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nombre='" + this.nombre + '\'' +
                ", edad=" + this.edad +
                '}';
    }
    @Override
    public boolean equals(Object obj) {
        if(o == null) return false;
        if(o == this) return true;
    }
    public static void main(String[] args) {
        Animal ameba = new Animal("Ameba", 120);
        
    }
}