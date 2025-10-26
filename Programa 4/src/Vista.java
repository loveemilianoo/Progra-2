import java.util.Scanner;
public class Vista {
    Scanner sc= new Scanner(System.in);

    public void mensajeM (String mensaje){
        System.out.println(mensaje);
    }

    public int leerDato (String mensaje){
        System.out.println(mensaje);
        return sc.nextInt();
    }

    public void mostrarR (double promedio, double porcentajeApro){
        System.out.println("El promedio es: "+ promedio);
        System.out.println(porcentajeApro);
    }
}
