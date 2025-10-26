package test;
import java.util.Stack;
public class Pila {
    Stack <Paciente>pila= new Stack <>();

    public void push(Paciente ele){
        pila.push(ele);
    }

    public void pop(){
        if (!pila.isEmpty()){
            Paciente paci= pila.peek();
            System.out.println("Salio el paciente"+paci.getNomb());
            pila.pop();
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void mostrarTope(){
        if(!pila.isEmpty()){
            Paciente paci= pila.peek();
            System.out.println("Paciente tope \nNombre:"+paci.getNomb()+
                    ", Enfermedad: "+paci.getEnfe()+", " +
                    "Clave: "+paci.getClave());
        }else{
            System.out.println("Pila Vacia");
        }
    }

    public void muestraPila(){
        if (!pila.isEmpty()){
            System.out.println("Pila: ");
            for (int i=pila.size()-1; i>=0; i--){
                Paciente paci= pila.get(i);
                System.out.println("Nombre: "+ paci.getNomb()+
                        ", Enfermedad: "+paci.getEnfe()+
                        ", Clave: " +
                        ""+paci.getClave());
            }
        }else{
            System.out.println("Pila Vacia");
        }
    }
}