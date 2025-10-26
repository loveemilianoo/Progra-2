import java.util.Scanner;
public class Vista {
    Scanner sc= new Scanner(System.in);

    public void escribirM(String mensaje){
        System.out.println(mensaje);
    }

    public int leerEntero (){
        int entero;
        entero= sc.nextInt();
        return (entero);
    }
}
