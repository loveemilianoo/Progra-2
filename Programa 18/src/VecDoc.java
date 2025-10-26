public class VecDoc {
    public String nombres[]= new String[5];

    public String[] getNombres() {
        return nombres;
    }
    public void setNombres(String[] nombres) {
        this.nombres = nombres;
    }

    public void mostrar() {
        System.out.println("Doctores ordenados:");
        for (String nombre : this.nombres) {
            System.out.print(nombre + " ");
        }
        System.out.println();
    }
}
