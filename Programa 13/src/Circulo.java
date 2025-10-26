class Circulo extends Figura{
    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
        calculaArea();
        calculaPeri();
    }

    @Override
    public void calculaArea(){
        area= (Math.PI*radio)*radio;
    }

    @Override
    public void calculaPeri(){
        perime= Math.PI*(2*radio);
    }
}
