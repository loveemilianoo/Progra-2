import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Programa 13 \nPrograma que calcula y muestra el área y perímetro de un círculo y " +
                "rectangulo usando clases abstractas \nEquipo 6 \n-Emiliano Hiddalgo \n-Richard Hernandéz \n-Santiago Cuevas");

        Scanner sc= new Scanner(System.in);
        System.out.println("Dame el radio del circulo");
        double rad= sc.nextDouble();
        Circulo circ= new Circulo(rad);
        circ.mostrar();

        System.out.println("Base del rectángulo");
        double bas= sc.nextDouble();
        System.out.println("Altura del rectángulo");
        double alt= sc.nextDouble();
        Rectangulo recta= new Rectangulo(bas,alt);
        recta.mostrar();
    }
}