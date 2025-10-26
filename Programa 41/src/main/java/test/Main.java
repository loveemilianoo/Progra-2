package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Cola col= new Cola();
        System.out.println("Equipo 06 \n Programa 41 " +
                "\nPrograma que almacene en una clase celular " +
                "los  celulares dados por el usuario" +
                "\nEmiliano Hidalgo \nRichard Hernandez \nSantiago Cuevas" );

        while (true) {
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Mostrar inicio");
            System.out.println("4. Mostrar final");
            System.out.println("5. Morstrar cola");
            System.out.println("6. Salir");
            int opci = sc.nextInt();

            switch (opci) {
                case 1:
                    System.out.println("Ingrese el Modelo del cel");
                    String mod = sc.next();
                    System.out.println("Ingrese la marca");
                    String marc= sc.next();
                    System.out.println("Ingrese cuantos pixeles tiene la camara");
                    int cam= sc.nextInt();
                    Celular celu= new Celular(mod, marc, cam);
                    col.insertar(celu);
                    break;
                case 2:
                    col.eliminar();
                    break;
                case 3:
                    col.mostrarFren();
                    break;
                case 4:
                    col.mostrarFin();
                    break;
                case 5:
                    col.mostrarCola();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}