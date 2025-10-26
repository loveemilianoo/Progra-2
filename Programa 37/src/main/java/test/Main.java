package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Pila stack= new Pila();
        System.out.println("Equipo 06 \n Programa 37 " +
                "\nPrograma que mediante las operaciones de una pila dinámica " +
                "almacene una clase paciente con clave nombre enfermedad dados por el usuario" +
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
                    System.out.println("Ingrese el nombre del paciente");
                    String nomb = sc.next();
                    System.out.println("Ingrese la enfermedad");
                    String enfe= sc.next();
                    System.out.println("Ingrese su clave");
                    int clave= sc.nextInt();
                    Paciente paci= new Paciente(nomb, enfe, clave);
                    stack.push(paci);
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