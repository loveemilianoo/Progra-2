package test;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BTree<Mueble> arbol = new BTree<>(2);

        while (true) {
            System.out.println("1. Insertar mueble");
            System.out.println("2. Eliminar mueble");
            System.out.println("3. Buscar mueble");
            System.out.println("4. Mostrar muebles en orden");
            System.out.println("5. Salir");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la clave: ");
                    int clave = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el precio: ");
                    double precio = sc.nextDouble();
                    Mueble mueble = new Mueble(clave, nombre, precio);
                    arbol.put(mueble);
                    System.out.println("Mueble insertado.");
                    break;

                case 2:
                    System.out.print("Ingrese la clave del mueble a eliminar: ");
                    int claveEliminar = sc.nextInt();

                    arbol.eliminar(claveEliminar); // Placeholder for delete method
                    System.out.println("Función eliminar no implementada.");
                    break;

                case 3:
                        System.out.print("Ingrese la clave del mueble a buscar: ");
                        int claveBuscar = sc.nextInt();
                        Mueble muebleBuscar = new Mueble(claveBuscar, "", 0.0); // Placeholder object
                        Mueble resultado = arbol.buscar(muebleBuscar);
                        if (resultado != null) {
                            System.out.println("Mueble encontrado: " + resultado);
                        } else {
                            System.out.println("Mueble no encontrado.");
                        }
                        break;

                case 4:
                    System.out.println("Muebles en orden: ");
                    arbol.mostrar(arbol.raiz);
                    System.out.println("Función mostrar no implementada.");
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    return;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}