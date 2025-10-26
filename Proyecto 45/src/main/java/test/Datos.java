package test;
public class Datos {

    public int clave;
    public String nombre, color;

    public Datos(int clave, String nombre, String color) {
        this.clave = clave;
        this.nombre = nombre;
        this.color = color;
    }

    public int getClave() {
        return clave;
    }

    @Override
    public String toString() {
        return "Datos{" +
                "clave=" + clave +
                ", nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
