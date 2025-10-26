package test;
public class Nodo {
    public Datos datos;
    public Nodo izq;
    public Nodo der;
    public int altura;

    public Nodo(Datos datos, Nodo izq, Nodo der, int altura) {
        this.datos = datos;
        this.izq = izq;
        this.der = der;
        this.altura = 0;
    }

    public Nodo getIzq() {
        return izq;
    }
    public void setIzq(Nodo izq) {
        this.izq = izq;
    }
    public Nodo getDer() {
        return der;
    }
    public void setDer(Nodo der) {
        this.der = der;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    public Datos getDatos() {
        return datos;
    }
    public void setDatos(Datos datos) {
        this.datos = datos;
    }

    @Override
    public String toString() {
        return "Nodo{" +
                "datos=" + datos +
                '}';
    }
}
