public class Multiplicacion {
        private int a;
        private int b;

        public int multiplicar(int a, int b){
            if (b<0){
                return -multiplicar(a,-b);
            }if (b==0){
                return 0;
            }
            return a+ multiplicar(a, b-1);
        }
}