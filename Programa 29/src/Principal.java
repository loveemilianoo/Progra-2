import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] temperaturas = new int[15];
        int[] diasOriginales = new int[15];
        System.out.println( "  Programa 29: \n Este programa  se almacena las temperaturas de un mes (15 días), buscar las siguientes " +
                "temperaturas con búsqueda binaria, decir el número de día de la temperatura buscada: ");
        System.out.println (" Emiliano Hidalgo \n Richard Hernandez \n Santiago Cuevas ");
        System.out.println("Ingrese las temperaturas de los 15 días:");
        for (int i = 0; i < 15; i++) {
            System.out.print("Día " + (i + 1) + ": ");
            temperaturas[i] = scanner.nextInt();
            diasOriginales[i] = i + 1;
        }

        Ordenar ordenar = new Ordenar();
        ordenar.ordenarBurbuja(temperaturas, diasOriginales);

        System.out.println("\nTemperaturas ordenadas:");
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println("Día " + diasOriginales[i] + ": " + temperaturas[i] + "°C");
        }

        System.out.print("\n¿Cuántas temperaturas quieres buscar? ");
        int cantidadBuscar = scanner.nextInt();
        int[] temperaturasBuscar = new int[cantidadBuscar];

        System.out.println("Ingresa las temperaturas a buscar:");
        for (int i = 0; i < cantidadBuscar; i++) {
            System.out.print("Temperatura " + (i + 1) + ": ");
            temperaturasBuscar[i] = scanner.nextInt();
        }

        BusquedaBinaria busqueda = new BusquedaBinaria();
        System.out.println("\nResultados de búsqueda:");
        for (int i = 0; i < cantidadBuscar; i++) {
            int diaEncontrado = busqueda.buscar(temperaturas, diasOriginales, temperaturasBuscar[i]);
            if (diaEncontrado != -1) {
                System.out.println("La temperatura " + temperaturasBuscar[i] + "°C se registró en el día " + diaEncontrado);
            } else {
                System.out.println("La temperatura " + temperaturasBuscar[i] + "°C no se encontró.");
            }
        }
    }
}