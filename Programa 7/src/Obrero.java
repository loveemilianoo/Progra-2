public class Obrero extends Empleado{
    private int horas;
    private int pagoxHora;

    public Obrero(String nombre, int rfc, int sueldoTo, int horas, int pagoxHora) {
        super(nombre, rfc, sueldoTo);
        this.horas = horas;
        this.pagoxHora = pagoxHora;
    }

    public  int sueldoTotal (){
        int total= horas*pagoxHora;
        return total;
    }

    public void mostrar (){
        System.out.println("RFC: "+rfc+"\nNombre: "+nombre+"\nHoras trabajadas: "+horas+"\nSueldo: $"+sueldoTotal() );
    }
}
