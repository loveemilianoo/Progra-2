package test;
public class ListaEnlazada {
    private Nodo cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void insertarInicio(String nombre) {
        Nodo nuevoNodo = new Nodo(nombre);
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
    }

    public void insertarFinal(String nombre) {
        Nodo nuevoNodo = new Nodo(nombre);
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

    public void eliminarInicio() {
        if (cabeza == null) {
            return;
        }
        cabeza = cabeza.siguiente;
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

    public void buscaNodo(String nombre){
        Nodo actual = cabeza;
        int contador = 0;
        while (actual != null){
            if(actual.nombre.equals(nombre)){
                System.out.println("Nodo encontrado en la posición: " + contador);
                return;
            }
            actual = actual.siguiente;
            contador++;
        }
        System.out.println("No encontrado");
    }

    public void imprimirLista() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.nombre + " ---->");
            actual = actual.siguiente;
        }
        System.out.println("Nulo");
    }
}