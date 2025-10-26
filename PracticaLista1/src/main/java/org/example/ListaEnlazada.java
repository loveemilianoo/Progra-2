package org.example;
public class ListaEnlazada {
    private Nodo cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void insertarInicio(int valor) {
        Nodo nuevoNodo = new Nodo(valor);
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
    }

    public void insertarFinal(int valor) {
        Nodo nuevoNodo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevoNodo;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevoNodo;
    }

    public void insertaEntreNodos(int valor, int posicion) {
        if (posicion == 0) {
            insertarInicio(valor);
            return;
        }
        Nodo nuevoNodo = new Nodo(valor);
        Nodo actual = cabeza;
        int contador = 1;
        while (actual != null && contador < posicion) {
            actual = actual.siguiente;
            contador++;
        }
        if (actual == null) {
            return;
        }
        nuevoNodo.siguiente = actual.siguiente;
        actual.siguiente = nuevoNodo;
    }

    public void imprimirLista() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.valor + " ---->");
            actual = actual.siguiente;
        }
        System.out.println("Nulo");
    }

    public void eliminarInicio() {
        if (cabeza == null) {
            return;
        }
        cabeza = cabeza.siguiente;
    }

    public void eliminaNodo(int posicion){
        if (cabeza== null){
            return;
        }
        if (posicion== 0){
            eliminarInicio();
        }
        Nodo actual = cabeza;
        int contador = 1;
        while (actual != null && contador < posicion){
            actual = actual.siguiente;
            contador++;
        }
        if (actual == null || actual.siguiente == null){
            return;
        }
        actual.siguiente = actual.siguiente.siguiente;
    }

    public void eliminaFin(){
        if(cabeza == null){
            return;
        }
        if(cabeza.siguiente == null){
            cabeza = null;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente.siguiente != null){
            actual = actual.siguiente;
        }
        actual.siguiente = null;
    }
}
