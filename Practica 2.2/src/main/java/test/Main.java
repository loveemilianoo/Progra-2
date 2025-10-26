package test;
public class Main {
    public static void main(String[] args) {
        Pila stack= new Pila();
        System.out.println("Hecho por Emiliano Hidalgo " +
                "\nMétodos Pilas con funciones visto en clase");

        System.out.println("--Prueba Push--");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.imprimePila();

        System.out.println("--Prueba Mostrar Tope--");
        stack.mostrarTope();

        System.out.println("--Prueba Pop--");
        stack.pop();
        stack.imprimePila();

        System.out.println("--Prueba Pila Vacia--");
        stack.pop();
        stack.pop();
        stack.pop();
        stack.imprimePila();
    }
}
