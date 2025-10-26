public class Empleado {
    protected int rfc;
    protected String nombre;
    protected int sueldoTo;

    public Empleado(String nombre, int rfc, int sueldoTo) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.sueldoTo = sueldoTo;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getRfc() {
        return rfc;
    }
    public void setRfc(int rfc) {
        this.rfc = rfc;
    }
    public int getSueldoTo() {
        return sueldoTo;
    }
    public void setSueldoTo(int sueldoTo) {
        this.sueldoTo = sueldoTo;
    }
}
