import java.util.Scanner;
public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Edades eda = new Edades();
        System.out.println("Programa 20 \nPrograma que pide las edades de 10 personas y las ordena " +
                "con el método de burbuja ID mostrar las edades sin ordenar y ordenadas" +
                "\nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");

        for(int k = 0; k < eda.edades.length; ++k) {
            System.out.println("Dame la edad " + (k + 1));
            eda.edades[k] = Integer.parseInt(sc.nextLine());
        }

        eda.imprime();
        eda.ordena();
        eda.imprime();
    }
}