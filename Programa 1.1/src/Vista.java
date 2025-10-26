import java.util.Scanner;
public class Vista {
    Scanner sc= new Scanner(System.in);

    public void escribirM(String mensaje){
        System.out.println(mensaje);
    }

    public void escribirR(String mensaje, float var){
        System.out.println(mensaje+" "+String.format("%.2f", var));
    }

    public void escribirE (String mensaje, int var){
        System.out.println(mensaje+" "+ var );
    }

    public int leerEntero (){
        int entero;
        entero= sc.nextInt();
        return (entero);
    }
}
