package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        AVJ arbol = new AVJ();
        System.out.println("Equipo 06 \n Programa 45 " +
                "\nPrograma que crea un AVL con flores " +
                "\nEmiliano Hidalgo \nRichard Hernandez \nSantiago Cuevas" );

        while (true) {
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Buscar");
            System.out.println("4. Mostrar Orden");
            System.out.println("5. Salir");
            int opci = sc.nextInt();

            switch (opci) {
                case 1:
                    System.out.print("Ingrese la clave: ");
                    int clave = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el color: ");
                    String color = sc.nextLine();
                    Datos datos = new Datos(clave, nombre, color);
                    arbol.insertarObj(datos);
                    System.out.println("Flor insertado.");
                    break;
                case 2:
                    System.out.print("Ingrese la clave de la flor a eliminar: ");
                    int claveEliminar = sc.nextInt();
                    arbol.eliminar(claveEliminar);
                    System.out.println("Flor eliminado.");
                    break;
                case 3:
                    System.out.print("Ingrese la clave de la flor a buscar: ");
                    int claveBuscar = sc.nextInt();
                    Nodo encontrado = arbol.buscar(claveBuscar);
                    if (encontrado == null) {
                        System.out.println("Flor no encontrado");
                    }
                    break;
                case 4:
                    System.out.println("Flores en orden: \n");
                    arbol.mostrar(arbol.raiz);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}
