package test;
public class Mueble implements Comparable <Mueble> {
    private int clave;
    private String nombre;
    private double precio;

    public Mueble(int clave, String nombre, double precio) {
        this.clave = clave;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getClave() {
        return clave;
    }
    public void setClave(int clave) {
        this.clave = clave;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int compareTo(Mueble otro) {
        return Integer.compare(this.clave, otro.clave);
    }

    @Override
    public String toString() {
        return "Mueble{" +
                "clave=" + clave +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
