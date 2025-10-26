import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        VecPaci vec1 = new VecPaci();
        VecDoc vec2 = new VecDoc();

        System.out.println("Programa 18 \nPrograma que Almacena la cantidad de pacientes de 5 doctores, teniendo 2 vectores, uno de nombres de doctores y otro de cantidad de pacientes correspondientes, los cuales se piden al usuario " +
                "\nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");

        for(int k=0; k< vec1.pacientes.length;k++) {
            System.out.println("Nombre del DR " + (k+1));
            vec2.nombres[k]=sc.nextLine();
            System.out.println("Dame el número de pacientes de la posición " +(k+1));
            vec1.pacientes[k]=  Integer.parseInt(sc.nextLine());
        }

        vec1.ordena(vec2);
        vec2.mostrar();
        vec1.mostrar();
    }
}