package test;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Deque;
public class Cola {
    Deque<Celular> cola= new LinkedList<>();

    public void insertar(Celular dato){
        cola.offer(dato);
    }

    public void eliminar(){
        Celular datoElim= cola.poll();
        if(datoElim != null){
            System.out.println("Se elimino el celular: "+datoElim.getMod());
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarCola(){
        if(!cola.isEmpty()){
            System.out.println("Cola: ");
            for (Celular dato : cola) {
                System.out.println(" " + dato.toString());
            }
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarFren(){
        if(!cola.isEmpty()){
            System.out.println("El frente de la cola es: "+cola.peek().toString());
        }else{
            System.out.println("Cola Vacía");
        }
    }

    public void mostrarFin(){
        if(!cola.isEmpty()){
            System.out.println("El final de la cola es: "+cola.getLast().toString());
        }else{
            System.out.println("Cola Vacía");
        }
    }
}