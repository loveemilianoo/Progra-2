public class Operaciones {
    int num1;
    int num2;
    int suma;
    int resta;
    int mul;
    float div;

    public void calSuma (){
        suma= num1+num2;
    }
    public void calResta (){
        resta= num1-num2;
    }
    public void calMul (){
        mul= num1*num2;
    }
    public void calDiv (){
        div= (float) num1 /num2;
    }

    public Operaciones (int num1, int num2){
        this.num1= num1;
        this.num2= num2;
    }

    public Operaciones (){
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }
    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int getSuma() {
        return suma;
    }
    public int getResta() {
        return resta;
    }
    public int getMul() {
        return mul;
    }
    public float getDiv() {
        return div;
    }
}
