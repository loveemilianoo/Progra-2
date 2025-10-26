public class Punto {
    int x;
    int y;

    public Punto (int x, int y){
        this.x= x;
        this.y= y;
    }

    public Punto(){
        this.x=0;
        this.y=0;
    }

    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }

    public String deterPosi (){

        if (x==0 && y==0){
            System.out.println("Se encuentra en el origen");
        }else if (x==0){
            System.out.println("Se encuentra en el eje Y");
        }else if (y==0){
            System.out.println("Se encuentra en el eje X");
        } else if (x>0 && y>0) {
            System.out.println("Se encuenta en el primer cuadrante");
        } else if (x<0 && y>0) {
            System.out.println("Se encuentra en el segundo cuadrante");
        } else if (x<0 && y<0) {
            System.out.println("Se encuentra en el tercer cuadrante");
        } else{
            System.out.println("Se encuentra en el cuarto cuadrante");
        }
        return "";
    }
}
