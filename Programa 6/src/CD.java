public class CD extends Producto{
    private int tiempo;

    public CD(String nombre, double precio, int tiempo) {
        super(nombre, precio);
        this.tiempo = tiempo;
    }

    public  void mostrar (){
        System.out.println("Nombre: "+nombre+"\nPrecio: "+precio+"\nDuración: "+tiempo+" minutos");
    }
}
