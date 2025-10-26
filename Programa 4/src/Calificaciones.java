public class Calificaciones {
    int [] calificaciones= new int[6];

    public void setCalificacion(int indice, int calificacion) {
        if (indice >=0 && indice<6){
            calificaciones [indice]= calificacion;
        }
    }

public double calPromedio (){
    int suma = 0;
    for (int i = 0; i < calificaciones.length; i++) {
        suma += calificaciones[i];
    }
    return (double) suma / calificaciones.length;
}

public double calcDeAprobados (){
        int contador= 0;
        for (int i=0; i < calificaciones.length ; i++){
            if (calificaciones[i]>= calPromedio()){
                contador++;
            }
        }
        return (contador* 100)/ calificaciones.length;
}
}
