import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Multiplicacion mul= new Multiplicacion();
        System.out.println("Programa 15 \nPrograma que calcula y muestra una multiplicación con sumas sucesivas con recursividad dados los datos por el usuario " +
                "\nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");
        System.out.println("Dame el primer número");
        int a= sc.nextInt();
        System.out.println("Dame el segundo número");
        int b= sc.nextInt();

        int res= mul.multiplicar(a,b);
        System.out.println("El resultado es: "+res);
    }
}