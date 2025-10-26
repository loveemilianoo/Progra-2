package test;
public class Producto {
    public int clave;
    public String nomb;
    public int cant;
    public Producto izq;
    public Producto der;

    public Producto(int clave, String nomb,
                    int cant, Producto izq, Producto der) {
        this.cant = cant;
        this.clave = clave;
        this.nomb = nomb;
        this.izq = null;
        this.der = null;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "Clave=" + clave +
                ", Nombre='" + nomb + '\'' +
                ", Cantidad=" + cant +
                '}';
    }
}
