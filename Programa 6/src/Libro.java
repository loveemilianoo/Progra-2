public class Libro extends Producto{
    private int paginas;

    public Libro(String nombre, double precio, int paginas) {
        super(nombre, precio);
        this.paginas = paginas;
    }

    public  void mostrar (){
        System.out.println("Nombre: "+nombre+"\nPrecio: "+precio+"\nPáginas: "+paginas);
    }
}
