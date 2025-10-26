package test;
import java.util.Stack;
public class Pila {
    Stack <String>pila= new Stack();

    public void pop(){
        if (!pila.isEmpty()){
            System.out.println("Salio el país"+pila.peek());
            pila.pop();
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void push(String ele){
        pila.push(ele);
    }

    public void mostrarTope(){
        if(!pila.isEmpty()){
            System.out.println("País tope: "+pila.peek());
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void muestraPila(){
        if (!pila.isEmpty()){
            System.out.println("Pila: ");
            for (int i=pila.size()-1; i>=0; i--){
                System.out.println(pila.get(i));
            }
        }else{
            System.out.println("Pila Vacia");
        }
    }
}
