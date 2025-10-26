public class Edades {
    public int edades[]= new int[12];

    public void ordena(int edades[], int izq, int der){
        int pivote = edades[izq];
        int i= izq;
        int j= der;
         while (i<j){
             while (edades[i]<= pivote && i<j){
                 i++;
             }
             while (edades[j] > pivote){
                 j--;
             }
             if (i<j){
                 int aux= edades[i];
                 edades[i]= edades[j];
                 edades[j]= aux;
             }
         }
        edades[izq]= edades[j];
         edades [j]= pivote;
         if (izq < (j-1)){
             ordena(edades, izq, j-1);
         }
         if ((j+1)< der){
             ordena(edades, j+1, der);
         }
    }

    public void extremos(){
        System.out.println("Edad más pequeña: "+edades[0]);
        System.out.println("Edad más grande: "+edades[edades.length-1]);
    }

    public void imprime() {
        System.out.println("Edades ------");
        for (int x = 0; x < edades.length; x++) {
            System.out.print(" "+edades[x]);
        }
        System.out.println();
    }
}
