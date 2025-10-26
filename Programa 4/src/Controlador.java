public class Controlador {
    public static void main(String[] args) {
        Vista pant= new Vista();
        Calificaciones cali= new Calificaciones();

        pant.mensajeM("Programa 4 \nPrograma que pide 15 calificaciones calcular y mostrar el " +
                "promedio de las calificaciones y el porcentaje de alumnos con calificación mayor o igual al promedio");
        pant.mensajeM("Hecho por el equipo 6 \n Emiliano Hidalgo \n Richard Hernandez \n Santiago Cuevas ");
        pant.mensajeM("Ingresa las 15 calificaciones");

        for (int j=0; j<6; j++){
            int calificacion= pant.leerDato("Calificacion "+(j+1)+":");
            cali.setCalificacion(j, calificacion);
        }
        double promedio= cali.calPromedio();
        double porcentajeApro= cali.calcDeAprobados();

        pant.mostrarR(promedio, porcentajeApro);
    }
}