public class Contorlador {
    public static void main(String[] args) {
        Vista pant= new Vista();
        Partido partidos []= new Partido[7];
        partidos [0]= new Partido(0,"Azul");
        partidos [1]= new Partido(0,"Rojo");
        partidos [2]= new Partido(0,"Amarillo");
        partidos [3]= new Partido(0,"Morado");
        partidos [4]= new Partido(0,"Negro");
        partidos [5]= new Partido(0,"Rosa");
        partidos [6]= new Partido(0,"Lila");

        pant.escribirM("Programa 3 \nPrograma que Pida los votos de 7 partidos, calcular el total de votos y " +
                "decir cuantos partidos tienen mas del 20% de los votos");
        pant.escribirM("Hecho por el equipo 6 \n Emiliano Hidalgo \n Richard Hernandez \n Santiago Cuevas");

        for (Partido partido: partidos){
            pant.escribirM("Ingresa los votos del partido: "+ partido.getNombre());
            int votos= pant.leerEntero();
            partido.setNumVotos(votos);
        }

        int total=  Partido.sumaVotos(partidos);
        pant.escribirM("Suma total "+total);
        float por20= Partido.porciento20((total));
        pant.escribirM("El 20% es: "+por20);

        for (Partido partido: partidos){
            if (partido.getNumVotos()> por20){
                pant.escribirM("El partido: "+partido.getNombre()+" tiene más del 20% de votos");
            }
        }
    }
}
