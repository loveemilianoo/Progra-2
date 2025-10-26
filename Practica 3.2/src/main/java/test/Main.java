package test;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hecho por Emiliano Hidalgo");
        Cola c1= new Cola();

        c1.insertar(10);
        c1.insertar(20);
        c1.insertar(30);
        System.out.println("--Prueba Mostrar final--");
        c1.mostrarFin();
        System.out.println("--Prueba Mostrar frente--");
        c1.mostrarFren();
        c1.mostrarCola();
        System.out.println("--Prueba Desencolar--");
        c1.eliminar();
        c1.mostrarCola();
        c1.eliminar();
        c1.mostrarCola();
        c1.eliminar();
        c1.eliminar();
        c1.mostrarCola();
    }
}