package test;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ListaEnlazada list = new ListaEnlazada();
        System.out.println("Equipo 06 \n Programa 30 " +
                "\nPrograma que crea una lista de alumnos implementando listas " +
                "enlazadas, administrar dicha información a través del menú \nEmiliano Hidalgo " +
                "\nRichard Hernandez \nSantiago Cuevas" );

        while (true){
            System.out.println("1. Instertar al Inicio");
            System.out.println("2. Instertar al Final");
            System.out.println("3. Eliminar Inicio");
            System.out.println("4. Eliminar Final");
            System.out.println("5. Buscar");
            System.out.println("6. Mostrar");
            System.out.println("7. Salir");
            int opci= sc.nextInt();

            switch (opci){
                case 1:
                    System.out.println("Ingrese el nombre del alumno");
                    String nombre = sc.next();
                    list.insertarInicio(nombre);
                    break;
                case 2:
                    System.out.println("Ingrese el nombre del alumno");
                    String nombre1 = sc.next();
                    list.insertarFinal(nombre1);
                    break;
                case 3:
                    list.eliminarInicio();
                    break;
                case 4:
                    list.eliminaFin();
                    break;
                case 5:
                    System.out.println("Ingrese el nombre del alumno a buscar");
                    String nombre2 = sc.next();
                    list.buscaNodo(nombre2);
                    break;
                case 6:
                    list.imprimirLista();
                    break;
                case 7:
                    System.out.println("Adiooossss");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}