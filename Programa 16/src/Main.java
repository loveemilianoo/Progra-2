import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Programa 16 \nPrograma que calcula y muestra la suma de los dígitos de una cifra con recursividad dados los datos por el usuario" +
                "\nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");
        System.out.println("Dame el número que quieres descomponer");
        int num= sc.nextInt();

        Digitos des= new Digitos(num);
        des.obtenerDigitos();
        System.out.println("La suma de los digitos es: "+des.obtenerSuma());
    }
}