package org.example;
public class Main {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        System.out.println("Hecho por Emiliano Hidalgo");

        lista.insertarInicio(10);
        lista.insertarInicio(20);
        lista.insertarInicio(30);
        lista.insertarFinal(40);
        lista.insertaEntreNodos(25, 2);
        System.out.println("Lista después de inserciones");
        lista.imprimirLista();
        lista.eliminarInicio();
        lista.eliminaFin();
        lista.eliminaNodo(1);
        System.out.println("Lista después de eliminaciones:");
        lista.imprimirLista();
    }
}