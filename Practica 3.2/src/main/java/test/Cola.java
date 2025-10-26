package test;
import java.util.Deque;
import java.util.LinkedList;
public class Cola {
    Deque<Integer> cola= new LinkedList<>();

    public void insertar(Integer dato){
        cola.offer(dato);
    }

    public void eliminar(){
        Integer datoElim= cola.poll();
        if(datoElim != null){
            System.out.println("Se elimino el dato: "+datoElim);
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarCola(){
        if(!cola.isEmpty()){
            System.out.println("Cola: ");
            for (Integer dato : cola) {
                System.out.println(" " + dato);
            }
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarFren(){
        if(!cola.isEmpty()){
            System.out.println("El frente de la cola es: "+cola.peek());
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarFin(){
        if(!cola.isEmpty()){
            System.out.println("El final de la cola es: "+cola.getLast());
        }else{
            System.out.println("Cola Vacía");
        }
    }
}
