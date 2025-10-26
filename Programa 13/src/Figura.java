abstract public class Figura {
    protected String nomb;
    protected double area;
    protected double perime;

    public Figura(String nomb) {
        this.nomb = nomb;
    }

    public abstract void calculaArea();
    public abstract void calculaPeri();

    public void mostrar(){
        System.out.println("Nombre "+ nomb+"\nÁrea: "+String.format("%.2f", area)+"\nPerimetro: "+String.format("%.2f", perime));
    }
}
