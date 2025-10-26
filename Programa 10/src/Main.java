import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Equipo equi = new Equipo();

        System.out.println("Programa 10 \nCrear una clase equipo con atributos (nombre y puntos) y con el método Cambiar(nombre), cambiar (puntos) y " +
                "cambiar (nombre y puntos) utilizando sobrecarga. Con un constructor inicializar equipo lobos puntos 7 un menú con las 3 opciones de cambio, pide los datos y muestra el cambio " +
                "\nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");

        while (true) {
            System.out.println("Menu de opciones");
            System.out.println("1. Cambiar nombre");
            System.out.println("2. Cambiar puntos");
            System.out.println("3. Cambiar nombre y puntos");
            System.out.println("4. Salir");

            int opci = sc.nextInt();
            sc.nextLine();

            switch (opci) {
                case 1:
                    System.out.println("Ingresa el nuevo nombre");
                    equi.cambiar(sc.nextLine());
                    break;
                case 2:
                    System.out.println("Ingresa los nuevos puntos");
                    equi.cambiar(sc.nextInt());
                    break;
                case 3:
                    System.out.println("Ingresa el nuevo nombre");
                    String nuevoNomb= sc.nextLine();
                    System.out.println("Y el nuevo puntaje");
                    equi.cambiar(nuevoNomb, sc.nextInt());
                    break;
                default:
                    System.out.println("Opción no valida");
                    break;
            }
            if (opci== 4){
                System.out.println("Ayooosshh");
                break;
            }
            System.out.println("------------------");
            equi.mostrar();
            System.out.println("------------------");
        }
    }
}