package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ABB arbol = new ABB();
        System.out.println("Equipo 06 \n Programa 43 " +
                "\nPrograma que crea un ABB con productos " +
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
                    System.out.print("Ingrese la clave del producto: ");
                    int clave = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese la cantidad del producto: ");
                    int cantidad = sc.nextInt();
                    Producto nuevo = new Producto(clave, nombre, cantidad, null, null);
                    arbol.insertar(nuevo);
                    System.out.println("Producto insertado.");
                    break;
                case 2:
                    System.out.print("Ingrese la clave del producto a eliminar: ");
                    int claveEliminar = sc.nextInt();
                    arbol.eliminar(claveEliminar);
                    System.out.println("Producto eliminado");
                    break;
                case 3:
                    System.out.print("Ingrese la clave del producto a buscar: ");
                    int claveBuscar = sc.nextInt();
                    Producto encontrado = arbol.buscar(claveBuscar);
                    if (encontrado != null) {
                        System.out.println("Producto encontrado: " + encontrado);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case 4:
                    System.out.println("Productos en orden:");
                    arbol.mostrarOrden();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
}
