public class Controlador {
    public static void main(String[] args) {
        Vista pant= new Vista();
        Punto vector= new Punto();
        pant.mostMensa("Programa 1 \nPrograma que dadas las coordenadas de un punto (x,y) decir en " +
                "que cuadrante está o si está en el origen, eje x o eje y pidiendo las coordenadas");
        pant.mostMensa("Hecho por el equipo 6 \n Emiliano Hidalgo \n Richard Hernandez \n Santiago Cuevas");

        pant.mostMensa("Prueba con constructor");
        vector.setX(-2);
        vector.setY(-3);
        pant.mostMensa(vector.deterPosi());

        pant.mostMensa("Dame nuevas coordenadas");
        int x= pant.leerDato("Dame el eje X");
        int y= pant.leerDato("Dame el eje Y");
        vector.setX(x);
        vector.setY(y);
        pant.mostMensa(vector.deterPosi());
    }
}

