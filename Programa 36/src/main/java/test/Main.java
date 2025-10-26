package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Pila stack= new Pila();
        System.out.println("Equipo 06 \n Programa 36 " +
                "\nPrograma que mediante la implementación de las operaciones " +
                "de una pila dinámica, almacene  paises dados por el usuario" +
                "\nEmiliano Hidalgo \nRichard Hernandez \nSantiago Cuevas" );

        while (true) {
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Mostrar tope");
            System.out.println("4. Mostrar pila");
            System.out.println("5. Salir");
            int opci = sc.nextInt();

            switch (opci) {
                case 1:
                    System.out.println("Ingrese el país");
                    String nombre = sc.next();
                    stack.push(nombre);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.mostrarTope();
                    break;
                case 4:
                    stack.muestraPila();
                    break;
                case 5:
                    System.out.println("Adiooossss");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}