public class Main {
    public static void main(String[] args) {
        Vista pant= new Vista();
        CD pelicula= new CD("El rey león", 300, 174);
        Libro lib= new Libro("La metamorfosis", 220, 280);
        pant.mensajeM("Programa 6 \nEn una editorial se publican libros y CD, se registra El titulo y el precio de ambos. Para el libro se registra " +
                "el no. de paginas y para el CD el tiempo de reproducción. Pedir y mostrar la información de cada publicación.");
        pant.mensajeM("Hecho por el equipo 6 \n Emiliano Hidalgo Gasca \n Richard Hernandez Díaz \n Santiago Cuevas Sanchez");
        pant.mensajeM("------------------------------");
        pelicula.mostrar();
        pant.mensajeM("------------------------------");
        lib.mostrar();
    }
}