public class Digitos {
    private int valor;

    public Digitos(int valor){
        this.valor=valor;
    }

    public int obtenerDigitos(){
        if(valor<10){
            return 1;
        } else{
            return 1+new Digitos(valor/10).obtenerDigitos();
        }
    }

    public int obtenerSuma(){
        if(valor<10){
            return valor;
        }
        return valor%10+new Digitos(valor/10).obtenerSuma();
    }
}
