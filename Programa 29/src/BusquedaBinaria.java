public class BusquedaBinaria {

    public int buscar(int[] temperaturas, int[] dias, int temp) {
        int inicio = 0, fin = temperaturas.length - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (temperaturas[medio] == temp) {
                return dias[medio];
            } else if (temperaturas[medio] < temp) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}