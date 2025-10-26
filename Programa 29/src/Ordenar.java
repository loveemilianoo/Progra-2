public class Ordenar {
    public void ordenarBurbuja(int[] temperaturas, int[] dias) {
        int n = temperaturas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (temperaturas[j] > temperaturas[j + 1]) {

                    int temp = temperaturas[j];
                    temperaturas[j] = temperaturas[j + 1];
                    temperaturas[j + 1] = temp;
                    int tempDia = dias[j];
                    dias[j] = dias[j + 1];
                    dias[j + 1] = tempDia;
                }
            }
        }
    }
}