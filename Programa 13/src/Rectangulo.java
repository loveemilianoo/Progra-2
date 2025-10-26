class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
        calculaArea();
        calculaPeri();
    }

    @Override
    public void calculaPeri() {
        perime= (2*base)+(2*altura);
    }
    @Override
    public void calculaArea() {
        area= base*altura;
    }
}
