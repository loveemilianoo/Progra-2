import java.util.Scanner;
public class Vista {
    Scanner sc= new Scanner(System.in);

    public static void mostMensa(String mensaje){
        System.out.println(mensaje);
    }

    public int leerDato (String mensaje){
        System.out.println(mensaje);
        return sc.nextInt();
    }
}
