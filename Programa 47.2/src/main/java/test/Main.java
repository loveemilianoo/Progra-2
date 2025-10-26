package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolB tree= new ArbolB(3);

        System.out.println("Equipo 06 \n Programa 47 " +
                "\nPrograma que crea un arbol B con muebles " +
                "\nEmiliano Hidalgo \nRichard Hernandez \nSantiago Cuevas");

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
                    Objeto mueble = new Objeto(clave, nombre, precio);
                    tree.insertar(mueble);
                    System.out.println("Mueble insertado.");
                    break;
                case 2:
                    System.out.print("Ingrese la clave del mueble a eliminar: ");
                    int claveEliminar = sc.nextInt();
                    tree.eliminar(claveEliminar);
                    System.out.println("Función eliminar no implementada.");
                    break;
                case 3:
                    System.out.print("Ingrese la clave del mueble a buscar: ");
                    int claveBuscar = sc.nextInt();
                    Objeto resultado = tree.buscar(claveBuscar);
                    if (resultado != null) {
                        System.out.println("Mueble encontrado: " + resultado);
                    } else {
                        System.out.println("Mueble no encontrado.");
                    }
                    break;
                case 4:
                    System.out.println("Muebles en orden: ");
                    tree.imprimir();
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