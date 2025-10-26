public class QuickSort {
    public int numeros[] = new int[9];
    public void ordenar(int numeros[], int izq, int der) {
        int pivote = numeros[izq];
        int i = izq;
        int j = der;
        int aux;
        while (i < j) {
            while (numeros[i] <= pivote && i < j) {
                i++;
            }
            while (numeros[j] > pivote) {
                j=j-1;
            }
            if (i < j) {
                aux = numeros[i];
                numeros[i] = numeros[j];
                numeros[j] = aux;
            }
        }
        numeros[izq] = numeros[j];
        numeros[j] = pivote;
        if (izq < j - 1) {
            ordenar(numeros, izq, j - 1);
        }
        if (j + 1 < der) {
            ordenar(numeros, j + 1, der);
        }
    }
}