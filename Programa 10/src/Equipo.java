public class Equipo {
    private String nombre;
    private int puntos;

    public Equipo() {
        this.nombre = "Lobos de cholula";
        this.puntos = 7;
    }

    public void cambiar (String nombre){
        this.nombre= nombre;
    }
    public void cambiar(int puntos){
        this.puntos= puntos;
    }
    public void cambiar (String nombre, int puntos){
        this.nombre= nombre;
        this.puntos= puntos;
    }

    public void mostrar(){
        System.out.println("Equipo: "+nombre+"\nPuntos: "+puntos);
    }
}
