import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Edades eda= new Edades();
        Edades vec= new Edades();

        System.out.println("Programa 25 \n Almacenar las edades de un un grupo de 12 " +
                "personas, decir cual fue la mayor y la menor edad  \nEquipo 6 \n-Emiliano Hiddalgo " +
                "\n-Richard Hernandéz \n-Santiago Cuevas");

        for (int k=0; k<eda.edades.length; k++){
            System.out.println("Dame la edad "+(k+1));
            eda.edades[k]= Integer.parseInt(sc.nextLine());
        }

        eda.imprime();
        eda.ordena(eda.edades, 0, eda.edades.length-1);
        eda.extremos();
        eda.imprime();
    }
}