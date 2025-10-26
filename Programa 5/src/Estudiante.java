public class Estudiante extends Persona{
    private int numEstu;
    private double notaFinal;

    public Estudiante(String nombre, String apellido, int edad, int codigoEstudiante, double notaFinal) {
        super(nombre, apellido, edad);
        this.numEstu = codigoEstudiante;
        this.notaFinal = notaFinal;
    }

    public void mostrarDAtos(){
        System.out.println("Nombre: "+nombre+"\n Apellido: "+apellido+"\n Edad: "+edad+"\n Codigo de Estudiante: "+ numEstu+"\n Nota Final: "+ notaFinal);
    }
}
