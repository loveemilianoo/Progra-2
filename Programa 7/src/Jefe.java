public class Jefe extends Empleado{
    private String depto;
    private int incre;

    public Jefe(String nombre, int rfc, int sueldoTo, String depto, int incre) {
        super(nombre, rfc, sueldoTo);
        this.depto = depto;
        this.incre = incre;
    }

    public  int sueldoTotal (){
        int total= sueldoTo+((sueldoTo*incre)/100);
        return total;
    }

    public void mostrar (){
        System.out.println("RFC: "+rfc+"\nNombre: "+nombre+"\nDepartamento: "+depto+"\nSueldo: $"+sueldoTotal());
    }
}
