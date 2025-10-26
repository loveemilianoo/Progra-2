public class Ventas {
    public int ventas []= new int [15];

    public void ordena(){
        for (int i=0; i< ventas.length; i++){
            int indice= ventas[i];
            int a= i-1;
            while (a>=0 && ventas[a]>indice){
                ventas [a+1]= ventas[a];
                a--;
            }
            ventas[a+1]=indice;
        }
        System.out.println("La media es: "+ventas[7]);
    }

    public void mostrar(){
        for (int j=0; j<ventas.length; j++){
            System.out.print(ventas[j]+" ");
        }
    }
}
