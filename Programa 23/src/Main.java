import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       Ventas ven= new Ventas();

         System.out.println("Programa 23 \nAlmacenar las ventas diarias registradas durante " +
                 "15 días, calcular el promedio de ventas ordenar y desplegar la mediana" +
                 "\nEquipo 6 \n-Emiliano Hiddalgo " +
                 "\n-Richard Hernandéz \n-Santiago Cuevas");

         for (int k=0; k<ven.ventas.length; k++){
             System.out.println("Dame las ventas del dia "+ (k+1));
             ven.ventas[k]= Integer.parseInt(sc.nextLine());
         }

         ven.mostrar();
         ven.ordena();
         ven.mostrar();
    }
}