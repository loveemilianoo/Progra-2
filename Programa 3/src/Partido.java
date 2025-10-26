public class Partido {
    int numVotos;
    String nombre;

    public Partido(int numVotos, String nombre) {
        this.numVotos = numVotos;
        this.nombre = nombre;
    }

    public int getNumVotos() {
        return numVotos;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNumVotos(int numVotos) {
        this.numVotos = numVotos;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static int sumaVotos (Partido [] partidos){
        int suma=0;
        for (Partido partido: partidos){
            suma = suma+partido.getNumVotos();
        }
        return suma;
    }

   public static float porciento20 (int sumaVoto){
     float  porc = (float)(sumaVoto * 20) / 100  ;
     return porc;
   }
}
