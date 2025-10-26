package test;
public class Cola {
    private Nodo frente;
    private Nodo fin;

    public void insertar(Integer dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (frente == null) {
            frente = fin = nuevoNodo;
        } else {
            fin.next = nuevoNodo;
            fin = nuevoNodo;
        }
    }

    public void eliminar(){
        if(frente != null){
            Integer datoElim= frente.dato;
            frente= frente.next;
            if (frente == null){
                fin= null;
            }
            System.out.println("Dato eliminado: "+datoElim);
            return;
        }else{
            System.out.println("Cola vacía");
        }
    }

    public void mostrarFren() {
        if (frente != null) {
            System.out.println("El frente de la cola es: " + frente.dato);
        } else {
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarCola() {
        if (frente == null) {
            System.out.println("Cola Vacía");
        } else {
            Nodo actual = frente;
            System.out.println("Cola: ");
            while (actual != null) {
                System.out.println(" " + actual.dato);
                actual = actual.next;
            }
        }
    }

    public void mostrarFin(){
        if (fin != null){
            System.out.println("Final de la cola: "+fin.dato);
        }else{
            System.out.println("Cola Vacía");
        }
    }
}