package test;
public class Main {
    public static void main(String[] args) {
        Pila stack= new Pila();
        System.out.println("Hecho por Emiliano Hidalgo " +
                "\nMétodos Pilas dinámicas con nodos visto en clase");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.imprimePila();

        System.out.println("Prueba Mostrar Tope");
        stack.imprimeTope();

        System.out.println("Prueba Pop");
        stack.pop();
        stack.imprimePila();

        System.out.println("Prueba Pila Vacia");
        stack.pop();
        stack.pop();
        stack.pop();
        stack.imprimePila();
    }
}