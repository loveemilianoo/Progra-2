public class Main {
    public static void main(String[] args) {
        Vista pant= new Vista();
        Jefe boss= new Jefe ("Emiliano",213,10000, "Maquila",20);
        Obrero peon= new Obrero("Orlo",456 ,0, 40, 80);
        pant.mensajeM("Programa 7 \nEn una empresa se tienen dos tipos de empleados (jefe y obrero), se tienen registrados el " +
                "RFC, Nombre y Sueldo de cada uno. Para el jefe además se requiere saber el departamento en el que es jefe " +
                "y el porcentaje de compensación que se le aumenta al sueldo. Para el obrero se requiere conocer el no. De " +
                "horas trabajadas a la quincena y el pago por hora. Finalmente calcular el sueldo total para ambos " +
                "tipos de empleado .Pedir información  y mostrar los sueldos. ");
        pant.mensajeM("Hecho por el equipo 6 \n Emiliano Hidalgo Gasca \n Richard Hernandez Díaz \n Santiago Cuevas Sanchez");
        pant.mensajeM("------------------------------");
        boss.mostrar();
        pant.mensajeM("------------------------------");
        peon.mostrar();
    }
}