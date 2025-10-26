package test;
import java.util.Stack;
public class Pila {
    Stack <Integer>pila= new Stack();

    public void pop(){
        if (!pila.isEmpty()){
            System.out.println("Salio el elemento "+pila.peek());
            pila.pop();
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void push(Integer ele){
        pila.push(ele);
        System.out.println("Se agregó: "+ele);
    }

    public void mostrarTope(){
        if(!pila.isEmpty()){
            System.out.println("Elemento tope: "+pila.peek());
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void imprimePila(){
        if (!pila.isEmpty()){
            System.out.println("Pila: ");
            for (int i=0; i<pila.size(); i++){
                System.out.println(pila.get(i));
            }
        }else{
            System.out.println("Pila Vacia");
        }
    }
}
