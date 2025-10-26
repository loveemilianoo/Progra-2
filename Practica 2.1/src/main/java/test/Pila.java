package test;
public class Pila {
    Nodo tope= null;

    public void push(int valor){
        Nodo nuevoNodo= new Nodo(valor);
        nuevoNodo.next= tope;
        tope= nuevoNodo;
    }

    public int pop(){
        if (tope != null){
            int eliminado= tope.valor;
            tope= tope.next;
            System.out.println("Se elimino el elemento: "+eliminado);
            return eliminado;
        }else{
            System.out.println("Pila Vacia");
            return -1;
        }
    }

    public void imprimePila(){
        if(tope != null){
            System.out.println("Pila: ");
            Nodo actual= tope;
            while (actual != null){
                System.out.println(actual.valor);
                actual= actual.next;
            }
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void imprimeTope(){
        if (tope != null){
            System.out.println("El tope es: "+ tope.valor);
        }else{
            System.out.println("Pila Vacaia");
        }
    }
}
