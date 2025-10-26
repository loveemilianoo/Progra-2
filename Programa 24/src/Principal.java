import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("Programa 24:\nPrograma que pide 10 numeros y los ordena con el método Quicksort  \n"
                + " Emiliano hidalgo\n Richard Hernandez\n Santiago cuevas");

        System.out.println("Ingrese 10 numeros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("\nnumeros ingresados (sin ordenar):");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        QuickSort quickSort = new QuickSort();
        quickSort.ordenar(numeros, 0, numeros.length - 1 );

        System.out.println("\n\n numeros ordenados:");
        for (int numero: numeros) {
            System.out.print(numero + " ");
        }
    }
}